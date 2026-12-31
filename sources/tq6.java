// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tq6 extends Exception {
    public final String a;
    public final boolean b;
    public final sq6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tq6(qq4 qq4Var, yq6 yq6Var, boolean z, int i) {
        this(r3, yq6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + qq4Var;
        String str2 = qq4Var.t;
        StringBuilder l = c50.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public tq6(String str, Throwable th, String str2, boolean z, sq6 sq6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = sq6Var;
        this.d = str3;
    }
}
