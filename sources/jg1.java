// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jg1 extends z2f {
    public a87 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ kg1 f;

    public jg1(kg1 kg1Var) {
        this.f = kg1Var;
    }

    @Override // z2f
    public final void a() {
        a87 a87Var = this.a;
        kg1 kg1Var = this.f;
        if (a87Var != null) {
            int indexOf = kg1Var.q0.indexOf(a87Var) + kg1Var.F.f;
            if (indexOf >= 0) {
                kg1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            kg1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        kg1Var.W = true;
        kg1Var.h1();
        gl.d3(new gs0(this, (byte) 27));
    }

    @Override // z2f
    public final void c() {
        kg1 kg1Var = this.f;
        kg1Var.L0 = kg1Var.getNotificationCenter().p(kg1.S0, kg1Var.L0, true);
    }

    @Override // z2f
    public final void d(View view) {
        if (view instanceof yc2) {
            this.f.h.add((yc2) view);
        }
    }
}
