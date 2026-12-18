// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c64 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ r18 h;
    public boolean d = false;
    public long f = -1;

    public c64(r18 r18Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = r18Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        r18 r18Var = this.h;
        switch (b) {
            case 0:
                i84 i84Var = (i84) r18Var;
                if (i84Var.x1 == null || i84Var.getVisibility() != 0 || !i84Var.O0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((pd7) r18Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            ep7.s1(this.a).Q4(2, 0, this.b, this.c, null);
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
                ep7.s1(this.a).Q4(10, 0, this.b, this.c, null);
            }
        }
    }
}
