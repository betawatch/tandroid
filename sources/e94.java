// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class e94 {
    public final r7c a;
    public final int[] b;

    public e94(r7c r7cVar, int... iArr) {
        if (iArr.length == 0) {
            bmd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = r7cVar;
        this.b = iArr;
    }
}
