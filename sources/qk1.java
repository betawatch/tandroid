// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qk1 extends erc {
    public final Activity a;
    public final int b;
    public final int c;
    public final iwb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ rk1 f;

    public qk1(rk1 rk1Var, Activity activity, int i, long j, int i2, iwb iwbVar) {
        this.f = rk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = iwbVar;
        i();
    }

    @Override // erc
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // erc
    public final View d(int i) {
        return new pk1(this.f, this.a, i, this.b, this.c, new be((Object) this, i, (byte) 14), this.d);
    }

    @Override // erc
    public final int e() {
        return this.e.size();
    }

    @Override // erc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : kh6.M0(2131748087, null) : kh6.M0(2131748088, null);
    }

    @Override // erc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((sgc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        rk1 rk1Var = this.f;
        if (!rk1Var.n.isEmpty()) {
            arrayList.add(sgc.E(1));
        }
        if (rk1Var.r.isEmpty()) {
            return;
        }
        arrayList.add(sgc.E(0));
    }
}
