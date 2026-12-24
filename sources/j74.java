// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j74 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ f38 h;
    public boolean d = false;
    public long f = -1;

    public j74(f38 f38Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = f38Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        f38 f38Var = this.h;
        switch (b) {
            case 0:
                p94 p94Var = (p94) f38Var;
                if (p94Var.x1 == null || p94Var.getVisibility() != 0 || !p94Var.O0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((cf7) f38Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            pq7.v1(this.a).U4(2, 0, this.b, this.c, null);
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
                pq7.v1(this.a).U4(10, 0, this.b, this.c, null);
            }
        }
    }
}
