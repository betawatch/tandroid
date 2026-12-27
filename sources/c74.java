// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c74 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ m28 h;
    public boolean d = false;
    public long f = -1;

    public c74(m28 m28Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = m28Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        m28 m28Var = this.h;
        switch (b) {
            case 0:
                i94 i94Var = (i94) m28Var;
                if (i94Var.x1 == null || i94Var.getVisibility() != 0 || !i94Var.O0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((ge7) m28Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            wp7.w1(this.a).W4(2, 0, this.b, this.c, null);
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
                wp7.w1(this.a).W4(10, 0, this.b, this.c, null);
            }
        }
    }
}
