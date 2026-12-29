// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qu6 extends Exception {
    public final String a;
    public final boolean b;
    public final pu6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qu6(et4 et4Var, vu6 vu6Var, boolean z, int i) {
        this(r3, vu6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + et4Var;
        String str2 = et4Var.t;
        StringBuilder l = h50.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public qu6(String str, Throwable th, String str2, boolean z, pu6 pu6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = pu6Var;
        this.d = str3;
    }
}
