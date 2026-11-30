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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sy2 extends ma9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ vy2 x;

    public sy2(vy2 vy2Var, Context context, ArrayList arrayList, boolean z) {
        Comparator taVar;
        this.x = vy2Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ry2 ry2Var = (ry2) arrayList.get(i);
                String upperCase = ry2Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(ry2Var);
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
                    ry2 ry2Var2 = new ry2();
                    ry2Var2.a = split[2];
                    ry2Var2.c = split[0];
                    String str = split[1];
                    ry2Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = ry2Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(ry2Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(xd6.D0().y != null ? xd6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            taVar = new kn0(collator, (byte) 0);
        } else {
            taVar = new ta((byte) 9);
        }
        Collections.sort(this.w, taVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new ln0(taVar, (byte) 2));
        }
    }

    @Override // z99
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // z99
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // ma9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // ma9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // ma9
    public final int R() {
        return this.w.size();
    }

    @Override // ma9
    public final View T(int i, View view) {
        return null;
    }

    @Override // ma9
    public final boolean V(int i, int i2, ub9 ub9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // ma9
    public final void W(int i, int i2, ub9 ub9Var) {
        if (ub9Var.f == 0) {
            ry2 ry2Var = (ry2) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            oqb oqbVar = (oqb) ub9Var.a;
            String str = null;
            CharSequence m = bw3.m(vy2.Z(ry2Var), oqbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + ry2Var.c;
            }
            oqbVar.c(m, str, false, false);
        }
    }

    @Override // ma9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final ry2 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (ry2) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View Y;
        Context context = this.r;
        if (i != 0) {
            Y = new up3(context, null);
            Y.setPadding(hl.M(24.0f), hl.M(8.0f), hl.M(24.0f), hl.M(8.0f));
        } else {
            Y = vy2.Y(context);
        }
        return new ba9(Y);
    }
}
