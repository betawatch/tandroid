// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qk1 extends zsc {
    public final Activity a;
    public final int b;
    public final int c;
    public final cyb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ rk1 f;

    public qk1(rk1 rk1Var, Activity activity, int i, long j, int i2, cyb cybVar) {
        this.f = rk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = cybVar;
        i();
    }

    @Override // zsc
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // zsc
    public final View d(int i) {
        return new pk1(this.f, this.a, i, this.b, this.c, new be((Object) this, i, (byte) 14), this.d);
    }

    @Override // zsc
    public final int e() {
        return this.e.size();
    }

    @Override // zsc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : ki6.M0(2131748063, null) : ki6.M0(2131748064, null);
    }

    @Override // zsc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((kic) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        rk1 rk1Var = this.f;
        if (!rk1Var.r.isEmpty()) {
            arrayList.add(kic.F(1));
        }
        if (rk1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(kic.F(0));
    }
}
