// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a84 extends b84 {
    public final z2c c;

    public a84(long j, z2c z2cVar) {
        super(j);
        this.c = z2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // b84
    public final String toString() {
        return super.toString() + this.c;
    }
}
