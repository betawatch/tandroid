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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l03 extends te9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ o03 x;

    public l03(o03 o03Var, Context context, ArrayList arrayList, boolean z) {
        Comparator vaVar;
        this.x = o03Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                k03 k03Var = (k03) arrayList.get(i);
                String upperCase = k03Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(k03Var);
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
                    k03 k03Var2 = new k03();
                    k03Var2.a = split[2];
                    k03Var2.c = split[0];
                    String str = split[1];
                    k03Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = k03Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(k03Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(jh6.D0().y != null ? jh6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            vaVar = new to0(collator, (byte) 0);
        } else {
            vaVar = new va((byte) 9);
        }
        Collections.sort(this.w, vaVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new uo0(vaVar, (byte) 2));
        }
    }

    @Override // ge9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // te9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // te9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // te9
    public final int R() {
        return this.w.size();
    }

    @Override // te9
    public final View T(int i, View view) {
        return null;
    }

    @Override // te9
    public final boolean V(int i, int i2, zf9 zf9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // te9
    public final void W(int i, int i2, zf9 zf9Var) {
        if (zf9Var.f == 0) {
            k03 k03Var = (k03) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            avb avbVar = (avb) zf9Var.a;
            String str = null;
            CharSequence m = ay3.m(o03.b0(k03Var), avbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + k03Var.c;
            }
            avbVar.c(m, str, false, false);
        }
    }

    @Override // te9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final k03 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (k03) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View a0;
        Context context = this.r;
        if (i != 0) {
            a0 = new qr3(context, null);
            a0.setPadding(am.M(24.0f), am.M(8.0f), am.M(24.0f), am.M(8.0f));
        } else {
            a0 = o03.a0(context);
        }
        return new ie9(a0);
    }
}
