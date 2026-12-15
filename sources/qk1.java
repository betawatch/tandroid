// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qk1 extends xsc {
    public final Activity a;
    public final int b;
    public final int c;
    public final ayb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ rk1 f;

    public qk1(rk1 rk1Var, Activity activity, int i, long j, int i2, ayb aybVar) {
        this.f = rk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = aybVar;
        i();
    }

    @Override // xsc
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // xsc
    public final View d(int i) {
        return new pk1(this.f, this.a, i, this.b, this.c, new be((Object) this, i, (byte) 14), this.d);
    }

    @Override // xsc
    public final int e() {
        return this.e.size();
    }

    @Override // xsc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : ii6.M0(2131748063, null) : ii6.M0(2131748064, null);
    }

    @Override // xsc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((iic) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        rk1 rk1Var = this.f;
        if (!rk1Var.r.isEmpty()) {
            arrayList.add(iic.F(1));
        }
        if (rk1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(iic.F(0));
    }
}
