// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tn6 extends Exception {
    public final String a;
    public final boolean b;
    public final sn6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tn6(ip4 ip4Var, yn6 yn6Var, boolean z, int i) {
        this(r3, yn6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + ip4Var;
        String str2 = ip4Var.t;
        StringBuilder l = b00.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public tn6(String str, Throwable th, String str2, boolean z, sn6 sn6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = sn6Var;
        this.d = str3;
    }
}
