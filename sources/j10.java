// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class j10 extends Exception {
    public final int a;
    public final boolean b;

    public j10(int i, boolean z) {
        super(cn9.k(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
