// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o03 extends cf9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ r03 x;

    public o03(r03 r03Var, Context context, ArrayList arrayList, boolean z) {
        Comparator waVar;
        this.x = r03Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                n03 n03Var = (n03) arrayList.get(i);
                String upperCase = n03Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(n03Var);
            }
        } else {
            try {
                InputStream open = a.b.getResources().getAssets().open("countries.txt");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    String[] split = readLine.split(";");
                    n03 n03Var2 = new n03();
                    n03Var2.a = split[2];
                    n03Var2.c = split[0];
                    String str = split[1];
                    n03Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = n03Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(n03Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(kh6.D0().y != null ? kh6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            waVar = new so0(collator, (byte) 0);
        } else {
            waVar = new wa((byte) 9);
        }
        Collections.sort(this.w, waVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new to0(waVar, (byte) 2));
        }
    }

    @Override // pe9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // pe9
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // cf9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // cf9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // cf9
    public final int R() {
        return this.w.size();
    }

    @Override // cf9
    public final View T(int i, View view) {
        return null;
    }

    @Override // cf9
    public final boolean V(int i, int i2, ig9 ig9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // cf9
    public final void W(int i, int i2, ig9 ig9Var) {
        if (ig9Var.f == 0) {
            n03 n03Var = (n03) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            evb evbVar = (evb) ig9Var.a;
            String str = null;
            CharSequence m = dy3.m(r03.a0(n03Var), evbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + n03Var.c;
            }
            evbVar.c(m, str, false, false);
        }
    }

    @Override // cf9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final n03 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (n03) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View Z;
        Context context = this.r;
        if (i != 0) {
            Z = new rr3(context, null);
            Z.setPadding(bm.M(24.0f), bm.M(8.0f), bm.M(24.0f), bm.M(8.0f));
        } else {
            Z = r03.Z(context);
        }
        return new re9(Z);
    }
}
