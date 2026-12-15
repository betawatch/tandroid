// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qk1 extends vsc {
    public final Activity a;
    public final int b;
    public final int c;
    public final yxb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ rk1 f;

    public qk1(rk1 rk1Var, Activity activity, int i, long j, int i2, yxb yxbVar) {
        this.f = rk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = yxbVar;
        i();
    }

    @Override // vsc
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // vsc
    public final View d(int i) {
        return new pk1(this.f, this.a, i, this.b, this.c, new be((Object) this, i, (byte) 14), this.d);
    }

    @Override // vsc
    public final int e() {
        return this.e.size();
    }

    @Override // vsc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : hi6.M0(2131748063, null) : hi6.M0(2131748064, null);
    }

    @Override // vsc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((gic) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        rk1 rk1Var = this.f;
        if (!rk1Var.r.isEmpty()) {
            arrayList.add(gic.F(1));
        }
        if (rk1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(gic.F(0));
    }
}
