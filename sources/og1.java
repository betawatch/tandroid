// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class og1 extends x7i {
    public n57 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ pg1 f;

    public og1(pg1 pg1Var) {
        this.f = pg1Var;
    }

    @Override // x7i
    public final void a() {
        n57 n57Var = this.a;
        pg1 pg1Var = this.f;
        if (n57Var != null) {
            int indexOf = pg1Var.t0.indexOf(n57Var) + pg1Var.I.f;
            if (indexOf >= 0) {
                pg1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            pg1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        pg1Var.Z = true;
        pg1Var.q1();
        pm.h3(new zs0(this, (byte) 28));
    }

    @Override // x7i
    public final void c() {
        pg1 pg1Var = this.f;
        pg1Var.O0 = pg1Var.getNotificationCenter().p(pg1.V0, pg1Var.O0, true);
    }

    @Override // x7i
    public final void d(View view) {
        if (view instanceof nb2) {
            this.f.h.add((nb2) view);
        }
    }
}
