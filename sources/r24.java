// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r24 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ nu7 h;
    public boolean d = false;
    public long f = -1;

    public r24(nu7 nu7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = nu7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        nu7 nu7Var = this.h;
        switch (b) {
            case 0:
                y44 y44Var = (y44) nu7Var;
                if (y44Var.u1 == null || y44Var.getVisibility() != 0 || !y44Var.L0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((y67) nu7Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            li7.s1(this.a).Q4(2, 0, this.b, this.c, null);
        }
        this.f = -1L;
    }

    public final void b() {
        if (this.d) {
            if (this.f == -1) {
                this.f = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.f > 2000) {
                this.e = true;
                this.f = System.currentTimeMillis();
                li7.s1(this.a).Q4(10, 0, this.b, this.c, null);
            }
        }
    }
}
