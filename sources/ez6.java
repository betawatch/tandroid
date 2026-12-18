// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ez6 extends Exception {
    public final String a;
    public final boolean b;
    public final dz6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ez6(ew4 ew4Var, jz6 jz6Var, boolean z, int i) {
        this(r3, jz6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + ew4Var;
        String str2 = ew4Var.t;
        StringBuilder l = y40.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public ez6(String str, Throwable th, String str2, boolean z, dz6 dz6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = dz6Var;
        this.d = str3;
    }
}
