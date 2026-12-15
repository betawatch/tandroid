// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kl9 implements qv7 {
    public final /* synthetic */ uv7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ cnc d;

    public kl9(uv7 uv7Var, int i, boolean z, cnc cncVar) {
        this.a = uv7Var;
        this.b = i;
        this.c = z;
        this.d = cncVar;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, uv7.I3);
        km9 f0 = km9.f0(this.b, this.c);
        if (f0 != null) {
            this.d.a(f0);
        }
    }
}
