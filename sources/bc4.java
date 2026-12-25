// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bc4 extends cc4 {
    public final dcc c;

    public bc4(long j, dcc dccVar) {
        super(j);
        this.c = dccVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // cc4
    public final String toString() {
        return super.toString() + this.c;
    }
}
