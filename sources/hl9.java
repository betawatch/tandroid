// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hl9 implements nv7 {
    public final /* synthetic */ rv7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ xmc d;

    public hl9(rv7 rv7Var, int i, boolean z, xmc xmcVar) {
        this.a = rv7Var;
        this.b = i;
        this.c = z;
        this.d = xmcVar;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, rv7.I3);
        hm9 f0 = hm9.f0(this.b, this.c);
        if (f0 != null) {
            this.d.a(f0);
        }
    }
}
