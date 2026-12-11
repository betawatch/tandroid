// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nk1 extends uqc {
    public final Activity a;
    public final int b;
    public final int c;
    public final ewb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ ok1 f;

    public nk1(ok1 ok1Var, Activity activity, int i, long j, int i2, ewb ewbVar) {
        this.f = ok1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = ewbVar;
        i();
    }

    @Override // uqc
    public final void b(View view, int i, int i2) {
        this.f.b.K(view);
    }

    @Override // uqc
    public final View d(int i) {
        return new mk1(this.f, this.a, i, this.b, this.c, new ae((Object) this, i, (byte) 14), this.d);
    }

    @Override // uqc
    public final int e() {
        return this.e.size();
    }

    @Override // uqc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : jh6.M0(2131748079, null) : jh6.M0(2131748080, null);
    }

    @Override // uqc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((ggc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ok1 ok1Var = this.f;
        if (!ok1Var.r.isEmpty()) {
            arrayList.add(ggc.E(1));
        }
        if (ok1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(ggc.E(0));
    }
}
