// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nq6 extends Exception {
    public final String a;
    public final boolean b;
    public final mq6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nq6(dr4 dr4Var, sq6 sq6Var, boolean z, int i) {
        this(r3, sq6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + dr4Var;
        String str2 = dr4Var.t;
        StringBuilder l = z00.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public nq6(String str, Throwable th, String str2, boolean z, mq6 mq6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = mq6Var;
        this.d = str3;
    }
}
