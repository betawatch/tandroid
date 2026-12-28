// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jt6 extends Exception {
    public final String a;
    public final boolean b;
    public final it6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jt6(dt4 dt4Var, ot6 ot6Var, boolean z, int i) {
        this(r3, ot6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + dt4Var;
        String str2 = dt4Var.t;
        StringBuilder l = h50.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public jt6(String str, Throwable th, String str2, boolean z, it6 it6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = it6Var;
        this.d = str3;
    }
}
