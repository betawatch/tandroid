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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f33 extends po9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ i33 x;

    public f33(i33 i33Var, Context context, ArrayList arrayList, boolean z) {
        Comparator waVar;
        this.x = i33Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                e33 e33Var = (e33) arrayList.get(i);
                String upperCase = e33Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(e33Var);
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
                    e33 e33Var2 = new e33();
                    e33Var2.a = split[2];
                    e33Var2.c = split[0];
                    String str = split[1];
                    e33Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = e33Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(e33Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(xo6.D0().y != null ? xo6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            waVar = new jq0(collator, (byte) 0);
        } else {
            waVar = new wa((byte) 9);
        }
        Collections.sort(this.w, waVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new kq0(waVar, (byte) 2));
        }
    }

    @Override // co9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // co9
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // po9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // po9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // po9
    public final int R() {
        return this.w.size();
    }

    @Override // po9
    public final View T(int i, View view) {
        return null;
    }

    @Override // po9
    public final boolean V(int i, int i2, vp9 vp9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // po9
    public final void W(int i, int i2, vp9 vp9Var) {
        if (vp9Var.f == 0) {
            e33 e33Var = (e33) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            b7c b7cVar = (b7c) vp9Var.a;
            String str = null;
            CharSequence m = u24.m(i33.h0(e33Var), b7cVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + e33Var.c;
            }
            b7cVar.c(m, str, false, false);
        }
    }

    @Override // po9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final e33 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (e33) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View g0;
        Context context = this.r;
        if (i != 0) {
            g0 = new dw3(context, null);
            g0.setPadding(cn.M(24.0f), cn.M(8.0f), cn.M(24.0f), cn.M(8.0f));
        } else {
            g0 = i33.g0(context);
        }
        return new eo9(g0);
    }
}
