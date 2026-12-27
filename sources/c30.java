// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c30 extends Exception {
    public final int a;
    public final boolean b;

    public c30(int i, boolean z) {
        super(uwb.i(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
