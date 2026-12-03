// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mq6 extends Exception {
    public final String a;
    public final boolean b;
    public final lq6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mq6(cr4 cr4Var, rq6 rq6Var, boolean z, int i) {
        this(r3, rq6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + cr4Var;
        String str2 = cr4Var.t;
        StringBuilder l = z00.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public mq6(String str, Throwable th, String str2, boolean z, lq6 lq6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = lq6Var;
        this.d = str3;
    }
}
