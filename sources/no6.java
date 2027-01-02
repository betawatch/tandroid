// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class no6 extends Exception {
    public final String a;
    public final boolean b;
    public final mo6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public no6(wo4 wo4Var, so6 so6Var, boolean z, int i) {
        this(r3, so6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + wo4Var;
        String str2 = wo4Var.t;
        StringBuilder l = b50.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public no6(String str, Throwable th, String str2, boolean z, mo6 mo6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = mo6Var;
        this.d = str3;
    }
}
