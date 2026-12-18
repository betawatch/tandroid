// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bi1 extends ojf {
    public ug7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ ci1 f;

    public bi1(ci1 ci1Var) {
        this.f = ci1Var;
    }

    @Override // ojf
    public final void a() {
        ug7 ug7Var = this.a;
        ci1 ci1Var = this.f;
        if (ug7Var != null) {
            int indexOf = ci1Var.t0.indexOf(ug7Var) + ci1Var.I.f;
            if (indexOf >= 0) {
                ci1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            ci1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        ci1Var.Z = true;
        ci1Var.q1();
        cm.f3(new rt0(this, (byte) 26));
    }

    @Override // ojf
    public final void c() {
        ci1 ci1Var = this.f;
        ci1Var.O0 = ci1Var.getNotificationCenter().p(ci1.V0, ci1Var.O0, true);
    }

    @Override // ojf
    public final void d(View view) {
        if (view instanceof bf2) {
            this.f.h.add((bf2) view);
        }
    }
}
