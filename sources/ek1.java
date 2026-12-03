// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ek1 extends noc {
    public final Activity a;
    public final int b;
    public final int c;
    public final rtb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ fk1 f;

    public ek1(fk1 fk1Var, Activity activity, int i, long j, int i2, rtb rtbVar) {
        this.f = fk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = rtbVar;
        i();
    }

    @Override // noc
    public final void b(View view, int i, int i2) {
        this.f.b.K(view);
    }

    @Override // noc
    public final View d(int i) {
        return new dk1(this.f, this.a, i, this.b, this.c, new ge((Object) this, i, (byte) 13), this.d);
    }

    @Override // noc
    public final int e() {
        return this.e.size();
    }

    @Override // noc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : of6.M0(2131748095, null) : of6.M0(2131748096, null);
    }

    @Override // noc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((bec) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        fk1 fk1Var = this.f;
        if (!fk1Var.n.isEmpty()) {
            arrayList.add(bec.E(1));
        }
        if (fk1Var.r.isEmpty()) {
            return;
        }
        arrayList.add(bec.E(0));
    }
}
