// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q23 {
    public final p23 a;
    public long b;
    public boolean c;
    public final wc2 d = new wc2(this, (byte) 21);

    public q23(p23 p23Var) {
        this.a = p23Var;
    }

    public final void a(long j) {
        if (this.c && this.b == j) {
            return;
        }
        this.b = j;
        if (j <= 0) {
            b();
            return;
        }
        this.c = true;
        wc2 wc2Var = this.d;
        an.r(wc2Var);
        an.i3(wc2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        an.r(this.d);
    }
}
