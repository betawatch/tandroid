// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d74 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ a38 h;
    public boolean d = false;
    public long f = -1;

    public d74(a38 a38Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = a38Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        a38 a38Var = this.h;
        switch (b) {
            case 0:
                j94 j94Var = (j94) a38Var;
                if (j94Var.x1 == null || j94Var.getVisibility() != 0 || !j94Var.O0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((ue7) a38Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            kq7.w1(this.a).W4(2, 0, this.b, this.c, null);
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
                kq7.w1(this.a).W4(10, 0, this.b, this.c, null);
            }
        }
    }
}
