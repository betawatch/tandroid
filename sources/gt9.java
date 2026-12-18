// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gt9 implements r18 {
    public final int a;
    public final reb b;
    public final ys9 c;
    public dt9 d;
    public boolean e;

    public gt9(int i, long j) {
        this.a = i;
        reb rebVar = new reb(i, 0L, false);
        this.b = rebVar;
        rebVar.p = j;
        ys9 ys9Var = new ys9(i, j, new hi7(this, (byte) 28));
        ys9Var.y = true;
        this.c = ys9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        v18.f(this.a).b(this, v18.J3);
        this.b.a();
        this.c.q(false);
        this.e = true;
    }

    public final void b() {
        if (this.e) {
            v18.f(this.a).n(this, v18.J3);
            this.b.f();
            this.c.i();
            this.e = false;
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dt9 dt9Var;
        if (i == v18.J3 && objArr[1] == this.b && (dt9Var = this.d) != null) {
            dt9Var.run();
        }
    }
}
