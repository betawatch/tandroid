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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class v03 extends wh9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ y03 x;

    public v03(y03 y03Var, Context context, ArrayList arrayList, boolean z) {
        Comparator waVar;
        this.x = y03Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                u03 u03Var = (u03) arrayList.get(i);
                String upperCase = u03Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(u03Var);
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
                    u03 u03Var2 = new u03();
                    u03Var2.a = split[2];
                    u03Var2.c = split[0];
                    String str = split[1];
                    u03Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = u03Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(u03Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(wi6.D0().y != null ? wi6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            waVar = new ro0(collator, (byte) 0);
        } else {
            waVar = new wa((byte) 9);
        }
        Collections.sort(this.w, waVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new so0(waVar, (byte) 2));
        }
    }

    @Override // jh9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // jh9
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // wh9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // wh9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // wh9
    public final int R() {
        return this.w.size();
    }

    @Override // wh9
    public final View T(int i, View view) {
        return null;
    }

    @Override // wh9
    public final boolean V(int i, int i2, cj9 cj9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // wh9
    public final void W(int i, int i2, cj9 cj9Var) {
        if (cj9Var.f == 0) {
            u03 u03Var = (u03) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            fzb fzbVar = (fzb) cj9Var.a;
            String str = null;
            CharSequence m = sy3.m(y03.a0(u03Var), fzbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + u03Var.c;
            }
            fzbVar.c(m, str, false, false);
        }
    }

    @Override // wh9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final u03 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (u03) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View Z;
        Context context = this.r;
        if (i != 0) {
            Z = new ks3(context, null);
            Z.setPadding(bm.M(24.0f), bm.M(8.0f), bm.M(24.0f), bm.M(8.0f));
        } else {
            Z = y03.Z(context);
        }
        return new lh9(Z);
    }
}
