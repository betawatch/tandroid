// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q14 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ jr7 h;
    public boolean d = false;
    public long f = -1;

    public q14(jr7 jr7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = jr7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        jr7 jr7Var = this.h;
        switch (b) {
            case 0:
                x34 x34Var = (x34) jr7Var;
                if (x34Var.u1 == null || x34Var.getVisibility() != 0 || !x34Var.L0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((w47) jr7Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            fg7.s1(this.a).P4(2, 0, this.b, this.c, null);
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
                fg7.s1(this.a).P4(10, 0, this.b, this.c, null);
            }
        }
    }
}
