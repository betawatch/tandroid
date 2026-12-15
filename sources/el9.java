// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class el9 implements kv7 {
    public final /* synthetic */ ov7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ qmc d;

    public el9(ov7 ov7Var, int i, boolean z, qmc qmcVar) {
        this.a = ov7Var;
        this.b = i;
        this.c = z;
        this.d = qmcVar;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, ov7.I3);
        em9 f0 = em9.f0(this.b, this.c);
        if (f0 != null) {
            this.d.a(f0);
        }
    }
}
