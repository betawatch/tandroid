// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class no6 extends Exception {
    public final String a;
    public final boolean b;
    public final lo6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public no6(np4 np4Var, so6 so6Var, boolean z, int i) {
        this(r3, so6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + np4Var;
        String str2 = np4Var.t;
        StringBuilder l = b10.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public no6(String str, Throwable th, String str2, boolean z, lo6 lo6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = lo6Var;
        this.d = str3;
    }
}
