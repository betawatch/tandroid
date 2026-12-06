// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fr6 extends Exception {
    public final String a;
    public final boolean b;
    public final er6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fr6(or4 or4Var, kr6 kr6Var, boolean z, int i) {
        this(r3, kr6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + or4Var;
        String str2 = or4Var.t;
        StringBuilder l = f10.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public fr6(String str, Throwable th, String str2, boolean z, er6 er6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = er6Var;
        this.d = str3;
    }
}
