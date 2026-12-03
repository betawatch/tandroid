// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class r82 extends hc9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ u82 x;

    public r82(u82 u82Var, Context context) {
        this.x = u82Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = ygc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(l69.f(i).e());
    }

    @Override // ub9
    public final String F(int i) {
        return null;
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // hc9
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // hc9
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // hc9
    public final View T(int i, View view) {
        return null;
    }

    @Override // hc9
    public final boolean V(int i, int i2, pd9 pd9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // hc9
    public final void W(int i, int i2, pd9 pd9Var) {
        if (pd9Var.f == 0) {
            g69 g69Var = (g69) pd9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof k69) {
                k69 k69Var = (k69) O;
                g69Var.a(k69Var, null, z);
                g69Var.d.a(this.x.N.contains(Integer.valueOf(k69Var.a)), false);
            }
        }
    }

    @Override // hc9, sc9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(l69.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View g69Var;
        Context context = this.w;
        if (i == 0) {
            g69Var = new g69(this.x.c, context, false);
        } else if (i != 1) {
            g69Var = new View(context);
            g69Var.setTag(-33024);
        } else {
            g69Var = new View(context);
            g69Var.setLayoutParams(new bd9(-1, pl.M(56.0f)));
            g69Var.setTag(-33024);
        }
        return new wb9(g69Var);
    }
}
