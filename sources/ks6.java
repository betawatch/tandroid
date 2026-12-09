// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ks6 extends Exception {
    public final String a;
    public final boolean b;
    public final js6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ks6(ur4 ur4Var, ps6 ps6Var, boolean z, int i) {
        this(r3, ps6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + ur4Var;
        String str2 = ur4Var.t;
        StringBuilder l = k10.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public ks6(String str, Throwable th, String str2, boolean z, js6 js6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = js6Var;
        this.d = str3;
    }
}
