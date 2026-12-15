// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f34 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ kv7 h;
    public boolean d = false;
    public long f = -1;

    public f34(kv7 kv7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = kv7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        kv7 kv7Var = this.h;
        switch (b) {
            case 0:
                m54 m54Var = (m54) kv7Var;
                if (m54Var.u1 == null || m54Var.getVisibility() != 0 || !m54Var.L0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((t77) kv7Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            ij7.s1(this.a).Q4(2, 0, this.b, this.c, null);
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
                ij7.s1(this.a).Q4(10, 0, this.b, this.c, null);
            }
        }
    }
}
