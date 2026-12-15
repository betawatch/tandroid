// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i34 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ ov7 h;
    public boolean d = false;
    public long f = -1;

    public i34(ov7 ov7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = ov7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        ov7 ov7Var = this.h;
        switch (b) {
            case 0:
                p54 p54Var = (p54) ov7Var;
                if (p54Var.u1 == null || p54Var.getVisibility() != 0 || !p54Var.L0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((x77) ov7Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            mj7.s1(this.a).Q4(2, 0, this.b, this.c, null);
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
                mj7.s1(this.a).Q4(10, 0, this.b, this.c, null);
            }
        }
    }
}
