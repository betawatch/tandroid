// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lu6 extends Exception {
    public final String a;
    public final boolean b;
    public final ku6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lu6(is4 is4Var, pu6 pu6Var, boolean z, int i) {
        this(r3, pu6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + is4Var;
        String str2 = is4Var.t;
        StringBuilder m = o40.m("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        m.append(Math.abs(i));
    }

    public lu6(String str, Throwable th, String str2, boolean z, ku6 ku6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = ku6Var;
        this.d = str3;
    }
}
