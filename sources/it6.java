// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class it6 extends Exception {
    public final String a;
    public final boolean b;
    public final gt6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public it6(is4 is4Var, mt6 mt6Var, boolean z, int i) {
        this(r3, mt6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + is4Var;
        String str2 = is4Var.t;
        StringBuilder m = o40.m("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        m.append(Math.abs(i));
    }

    public it6(String str, Throwable th, String str2, boolean z, gt6 gt6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = gt6Var;
        this.d = str3;
    }
}
