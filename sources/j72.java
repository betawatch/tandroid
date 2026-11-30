// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j72 extends ma9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ m72 x;

    public j72(m72 m72Var, Context context) {
        this.x = m72Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = wec.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(p49.f(i).e());
    }

    @Override // z99
    public final String F(int i) {
        return null;
    }

    @Override // z99
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // ma9
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // ma9
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // ma9
    public final View T(int i, View view) {
        return null;
    }

    @Override // ma9
    public final boolean V(int i, int i2, ub9 ub9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // ma9
    public final void W(int i, int i2, ub9 ub9Var) {
        if (ub9Var.f == 0) {
            k49 k49Var = (k49) ub9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof o49) {
                o49 o49Var = (o49) O;
                k49Var.a(o49Var, null, z);
                k49Var.d.a(this.x.x.contains(Integer.valueOf(o49Var.a)), false);
            }
        }
    }

    @Override // ma9, xa9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(p49.f(this.s).e());
        X(false);
        this.x.P();
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View k49Var;
        Context context = this.w;
        if (i == 0) {
            k49Var = new k49(this.x.a, context, false);
        } else if (i != 1) {
            k49Var = new View(context);
            k49Var.setTag(-33024);
        } else {
            k49Var = new View(context);
            k49Var.setLayoutParams(new gb9(-1, hl.M(56.0f)));
            k49Var.setTag(-33024);
        }
        return new ba9(k49Var);
    }
}
