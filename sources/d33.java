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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d33 extends pn9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ g33 x;

    public d33(g33 g33Var, Context context, ArrayList arrayList, boolean z) {
        Comparator waVar;
        this.x = g33Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                c33 c33Var = (c33) arrayList.get(i);
                String upperCase = c33Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(c33Var);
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
                    c33 c33Var2 = new c33();
                    c33Var2.a = split[2];
                    c33Var2.c = split[0];
                    String str = split[1];
                    c33Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = c33Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(c33Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(uo6.D0().y != null ? uo6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            waVar = new iq0(collator, (byte) 0);
        } else {
            waVar = new wa((byte) 9);
        }
        Collections.sort(this.w, waVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new jq0(waVar, (byte) 2));
        }
    }

    @Override // cn9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // cn9
    public final void G(un9 un9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // pn9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // pn9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // pn9
    public final int R() {
        return this.w.size();
    }

    @Override // pn9
    public final View T(int i, View view) {
        return null;
    }

    @Override // pn9
    public final boolean V(int i, int i2, vo9 vo9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // pn9
    public final void W(int i, int i2, vo9 vo9Var) {
        if (vo9Var.f == 0) {
            c33 c33Var = (c33) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            u5c u5cVar = (u5c) vo9Var.a;
            String str = null;
            CharSequence m = s24.m(g33.h0(c33Var), u5cVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + c33Var.c;
            }
            u5cVar.c(m, str, false, false);
        }
    }

    @Override // pn9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final c33 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (c33) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View g0;
        Context context = this.r;
        if (i != 0) {
            g0 = new bw3(context, null);
            g0.setPadding(cn.M(24.0f), cn.M(8.0f), cn.M(24.0f), cn.M(8.0f));
        } else {
            g0 = g33.g0(context);
        }
        return new en9(g0);
    }
}
