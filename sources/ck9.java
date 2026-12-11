// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ck9 implements nu7 {
    public final /* synthetic */ ru7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ xkc d;

    public ck9(ru7 ru7Var, int i, boolean z, xkc xkcVar) {
        this.a = ru7Var;
        this.b = i;
        this.c = z;
        this.d = xkcVar;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, ru7.I3);
        bl9 f0 = bl9.f0(this.b, this.c);
        if (f0 != null) {
            this.d.a(f0);
        }
    }
}
