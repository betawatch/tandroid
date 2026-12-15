// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class im9 implements qv7 {
    public final int a;
    public final x6b b;
    public final am9 c;
    public fm9 d;
    public boolean e;

    public im9(int i, long j) {
        this.a = i;
        x6b x6bVar = new x6b(i, 0L, false);
        this.b = x6bVar;
        x6bVar.p = j;
        am9 am9Var = new am9(i, j, new ob7(this, (byte) 29));
        am9Var.x = true;
        this.c = am9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        uv7.f(this.a).b(this, uv7.J3);
        this.b.a();
        this.c.q(false);
        this.e = true;
    }

    public final void b() {
        if (this.e) {
            uv7.f(this.a).n(this, uv7.J3);
            this.b.f();
            this.c.i();
            this.e = false;
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fm9 fm9Var;
        if (i == uv7.J3 && objArr[1] == this.b && (fm9Var = this.d) != null) {
            fm9Var.run();
        }
    }
}
