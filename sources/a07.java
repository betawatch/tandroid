// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class a07 extends Exception {
    public final String a;
    public final boolean b;
    public final zz6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a07(gx4 gx4Var, f07 f07Var, boolean z, int i) {
        this(r3, f07Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + gx4Var;
        String str2 = gx4Var.t;
        StringBuilder l = y50.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public a07(String str, Throwable th, String str2, boolean z, zz6 zz6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = zz6Var;
        this.d = str3;
    }
}
