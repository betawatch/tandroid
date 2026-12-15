// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cm9 implements kv7 {
    public final int a;
    public final r6b b;
    public final ul9 c;
    public zl9 d;
    public boolean e;

    public cm9(int i, long j) {
        this.a = i;
        r6b r6bVar = new r6b(i, 0L, false);
        this.b = r6bVar;
        r6bVar.p = j;
        ul9 ul9Var = new ul9(i, j, new lc7(this, (byte) 28));
        ul9Var.x = true;
        this.c = ul9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        ov7.f(this.a).b(this, ov7.J3);
        this.b.a();
        this.c.q(false);
        this.e = true;
    }

    public final void b() {
        if (this.e) {
            ov7.f(this.a).n(this, ov7.J3);
            this.b.f();
            this.c.i();
            this.e = false;
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zl9 zl9Var;
        if (i == ov7.J3 && objArr[1] == this.b && (zl9Var = this.d) != null) {
            zl9Var.run();
        }
    }
}
