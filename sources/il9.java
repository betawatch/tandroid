// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class il9 implements ov7 {
    public final /* synthetic */ sv7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ zmc d;

    public il9(sv7 sv7Var, int i, boolean z, zmc zmcVar) {
        this.a = sv7Var;
        this.b = i;
        this.c = z;
        this.d = zmcVar;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, sv7.I3);
        im9 f0 = im9.f0(this.b, this.c);
        if (f0 != null) {
            this.d.a(f0);
        }
    }
}
