// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class em1 extends xoe {
    public final Activity a;
    public final int b;
    public final int c;
    public final krd d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ fm1 f;

    public em1(fm1 fm1Var, Activity activity, int i, long j, int i2, krd krdVar) {
        this.f = fm1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = krdVar;
        i();
    }

    @Override // xoe
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // xoe
    public final View d(int i) {
        return new dm1(this.f, this.a, i, this.b, this.c, new bf((Object) this, i, (byte) 14), this.d);
    }

    @Override // xoe
    public final int e() {
        return this.e.size();
    }

    @Override // xoe
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : qo6.M0(2131747986, null) : qo6.M0(2131747987, null);
    }

    @Override // xoe
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((lce) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        fm1 fm1Var = this.f;
        if (!fm1Var.r.isEmpty()) {
            arrayList.add(lce.F(1));
        }
        if (fm1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(lce.F(0));
    }
}
