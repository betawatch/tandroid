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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class px2 extends v79 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ sx2 x;

    public px2(sx2 sx2Var, Context context, ArrayList arrayList, boolean z) {
        Comparator waVar;
        this.x = sx2Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ox2 ox2Var = (ox2) arrayList.get(i);
                String upperCase = ox2Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(ox2Var);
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
                    ox2 ox2Var2 = new ox2();
                    ox2Var2.a = split[2];
                    ox2Var2.c = split[0];
                    String str = split[1];
                    ox2Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = ox2Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(ox2Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(md6.D0().y != null ? md6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            waVar = new zo0(collator, (byte) 0);
        } else {
            waVar = new wa((byte) 9);
        }
        Collections.sort(this.w, waVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new ap0(waVar, (byte) 2));
        }
    }

    @Override // i79
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // v79
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // v79
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // v79
    public final int R() {
        return this.w.size();
    }

    @Override // v79
    public final View T(int i, View view) {
        return null;
    }

    @Override // v79
    public final boolean V(int i, int i2, z89 z89Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // v79
    public final void W(int i, int i2, z89 z89Var) {
        if (z89Var.f == 0) {
            ox2 ox2Var = (ox2) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            tte tteVar = (tte) z89Var.a;
            String str = null;
            CharSequence m = lw3.m(sx2.g0(ox2Var), tteVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + ox2Var.c;
            }
            tteVar.c(m, str, false, false);
        }
    }

    @Override // v79
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final ox2 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (ox2) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View e0;
        Context context = this.r;
        if (i != 0) {
            e0 = new yp3(context, null);
            e0.setPadding(pm.M(24.0f), pm.M(8.0f), pm.M(24.0f), pm.M(8.0f));
        } else {
            e0 = sx2.e0(context);
        }
        return new k79(e0);
    }
}
