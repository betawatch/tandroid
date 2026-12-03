// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class oq6 extends Exception {
    public final String a;
    public final boolean b;
    public final nq6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oq6(er4 er4Var, tq6 tq6Var, boolean z, int i) {
        this(r3, tq6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + er4Var;
        String str2 = er4Var.t;
        StringBuilder l = a10.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public oq6(String str, Throwable th, String str2, boolean z, nq6 nq6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = nq6Var;
        this.d = str3;
    }
}
