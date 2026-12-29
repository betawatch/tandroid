// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ne9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ af9 n;

    public /* synthetic */ ir1(jr1 jr1Var, int i, boolean z, ne9 ne9Var, float f, float f2, af9 af9Var, byte b) {
        this.a = b;
        this.b = jr1Var;
        this.c = i;
        this.d = z;
        this.e = ne9Var;
        this.f = f;
        this.h = f2;
        this.n = af9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                nm.i3(new ir1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                yv1 yv1Var = this.b.s;
                hh0 U6 = yv1Var.U6(this.c, true);
                if (this.d) {
                    i = ((e) yv1Var).currentAccount;
                    we9.d(yv1Var, this.e, U6, null, this.f, this.h, this.n, i, 1);
                    we9.f();
                    break;
                }
                break;
        }
    }
}
