// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t04 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ hq7 h;
    public boolean d = false;
    public long f = -1;

    public t04(hq7 hq7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = hq7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        hq7 hq7Var = this.h;
        switch (b) {
            case 0:
                a34 a34Var = (a34) hq7Var;
                if (a34Var.u1 == null || a34Var.getVisibility() != 0 || !a34Var.L0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((x37) hq7Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            ef7.s1(this.a).P4(2, 0, this.b, this.c, null);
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
                ef7.s1(this.a).P4(10, 0, this.b, this.c, null);
            }
        }
    }
}
