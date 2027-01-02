// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j04 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ fq7 h;
    public boolean d = false;
    public long f = -1;

    public j04(fq7 fq7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = fq7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        fq7 fq7Var = this.h;
        switch (b) {
            case 0:
                d24 d24Var = (d24) fq7Var;
                if (d24Var.x1 == null || d24Var.getVisibility() != 0 || !d24Var.O0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((u27) fq7Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            rd7.w1(this.a).U4(2, 0, this.b, this.c, null);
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
                rd7.w1(this.a).U4(10, 0, this.b, this.c, null);
            }
        }
    }
}
