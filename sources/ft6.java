// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ft6 extends Exception {
    public final String a;
    public final boolean b;
    public final dt6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ft6(fs4 fs4Var, jt6 jt6Var, boolean z, int i) {
        this(r3, jt6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + fs4Var;
        String str2 = fs4Var.t;
        StringBuilder m = o40.m("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        m.append(Math.abs(i));
    }

    public ft6(String str, Throwable th, String str2, boolean z, dt6 dt6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = dt6Var;
        this.d = str3;
    }
}
