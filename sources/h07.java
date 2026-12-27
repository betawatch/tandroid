// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h07 extends Exception {
    public final String a;
    public final boolean b;
    public final g07 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h07(cx4 cx4Var, m07 m07Var, boolean z, int i) {
        this(r3, m07Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + cx4Var;
        String str2 = cx4Var.t;
        StringBuilder l = w50.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public h07(String str, Throwable th, String str2, boolean z, g07 g07Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = g07Var;
        this.d = str3;
    }
}
