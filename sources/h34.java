// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class h34 {
    public final int a;
    public final long b;
    public final long c;
    public boolean e;
    public final /* synthetic */ byte g;
    public final /* synthetic */ tw7 h;
    public boolean d = false;
    public long f = -1;

    public h34(tw7 tw7Var, int i, long j, long j2, byte b) {
        this.g = b;
        this.h = tw7Var;
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final void a() {
        boolean z;
        byte b = this.g;
        tw7 tw7Var = this.h;
        switch (b) {
            case 0:
                n54 n54Var = (n54) tw7Var;
                if (n54Var.u1 == null || n54Var.getVisibility() != 0 || !n54Var.L0) {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
                break;
            default:
                z = ((b97) tw7Var).N();
                break;
        }
        this.d = z;
        if (z) {
            return;
        }
        if (this.e) {
            pk7.u1(this.a).S4(2, 0, this.b, this.c, null);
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
                pk7.u1(this.a).S4(10, 0, this.b, this.c, null);
            }
        }
    }
}
