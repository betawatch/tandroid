// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d03 {
    public final c03 a;
    public long b;
    public boolean c;
    public final ge2 d = new ge2(this, (byte) 19);

    public d03(c03 c03Var) {
        this.a = c03Var;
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
        ge2 ge2Var = this.d;
        ul.r(ge2Var);
        ul.f3(ge2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        ul.r(this.d);
    }
}
