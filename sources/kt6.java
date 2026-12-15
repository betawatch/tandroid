// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kt6 extends Exception {
    public final String a;
    public final boolean b;
    public final it6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kt6(is4 is4Var, ot6 ot6Var, boolean z, int i) {
        this(r3, ot6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + is4Var;
        String str2 = is4Var.t;
        StringBuilder m = o40.m("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        m.append(Math.abs(i));
    }

    public kt6(String str, Throwable th, String str2, boolean z, it6 it6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = it6Var;
        this.d = str3;
    }
}
