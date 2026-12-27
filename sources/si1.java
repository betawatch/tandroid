// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class si1 extends w3h {
    public hh7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ ti1 f;

    public si1(ti1 ti1Var) {
        this.f = ti1Var;
    }

    @Override // w3h
    public final void a() {
        hh7 hh7Var = this.a;
        ti1 ti1Var = this.f;
        if (hh7Var != null) {
            int indexOf = ti1Var.t0.indexOf(hh7Var) + ti1Var.I.f;
            if (indexOf >= 0) {
                ti1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            ti1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        ti1Var.Z = true;
        ti1Var.q1();
        an.h3(new lu0(this, (byte) 28));
    }

    @Override // w3h
    public final void c() {
        ti1 ti1Var = this.f;
        ti1Var.O0 = ti1Var.getNotificationCenter().p(ti1.V0, ti1Var.O0, true);
    }

    @Override // w3h
    public final void d(View view) {
        if (view instanceof vf2) {
            this.f.h.add((vf2) view);
        }
    }
}
