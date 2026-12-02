// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tp6 extends Exception {
    public final String a;
    public final boolean b;
    public final sp6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tp6(jq4 jq4Var, yp6 yp6Var, boolean z, int i) {
        this(r3, yp6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + jq4Var;
        String str2 = jq4Var.t;
        StringBuilder l = m00.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public tp6(String str, Throwable th, String str2, boolean z, sp6 sp6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = sp6Var;
        this.d = str3;
    }
}
