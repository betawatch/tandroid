// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class up6 extends Exception {
    public final String a;
    public final boolean b;
    public final tp6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public up6(kq4 kq4Var, zp6 zp6Var, boolean z, int i) {
        this(r3, zp6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + kq4Var;
        String str2 = kq4Var.t;
        StringBuilder l = m00.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public up6(String str, Throwable th, String str2, boolean z, tp6 tp6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = tp6Var;
        this.d = str3;
    }
}
