// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e30 extends Exception {
    public final int a;
    public final boolean b;

    public e30(int i, boolean z) {
        super(bxb.i(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
