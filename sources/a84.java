// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a84 extends b84 {
    public final x2c c;

    public a84(long j, x2c x2cVar) {
        super(j);
        this.c = x2cVar;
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
