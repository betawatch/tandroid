// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class p14 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ kr7 h;
    public boolean d = false;
    public long f = -1;

    public p14(kr7 kr7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = kr7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        kr7 kr7Var = this.h;
        switch (b) {
            case 0:
                w34 w34Var = (w34) kr7Var;
                if (w34Var.u1 == null || w34Var.getVisibility() != 0 || !w34Var.L0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((v47) kr7Var).N();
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
