// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jh1 extends rzh {
    public dc7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ kh1 f;

    public jh1(kh1 kh1Var) {
        this.f = kh1Var;
    }

    @Override // rzh
    public final void a() {
        dc7 dc7Var = this.a;
        kh1 kh1Var = this.f;
        if (dc7Var != null) {
            int indexOf = kh1Var.t0.indexOf(dc7Var) + kh1Var.I.f;
            if (indexOf >= 0) {
                kh1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            kh1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        kh1Var.Z = true;
        kh1Var.q1();
        nm.h3(new nt0(this, (byte) 28));
    }

    @Override // rzh
    public final void c() {
        kh1 kh1Var = this.f;
        kh1Var.O0 = kh1Var.getNotificationCenter().p(kh1.V0, kh1Var.O0, true);
    }

    @Override // rzh
    public final void d(View view) {
        if (view instanceof pd2) {
            this.f.h.add((pd2) view);
        }
    }
}
