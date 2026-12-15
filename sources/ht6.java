// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ht6 extends Exception {
    public final String a;
    public final boolean b;
    public final ft6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ht6(hs4 hs4Var, lt6 lt6Var, boolean z, int i) {
        this(r3, lt6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + hs4Var;
        String str2 = hs4Var.t;
        StringBuilder m = o40.m("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        m.append(Math.abs(i));
    }

    public ht6(String str, Throwable th, String str2, boolean z, ft6 ft6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = ft6Var;
        this.d = str3;
    }
}
