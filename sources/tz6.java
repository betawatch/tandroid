// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tz6 extends Exception {
    public final String a;
    public final boolean b;
    public final sz6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tz6(bx4 bx4Var, yz6 yz6Var, boolean z, int i) {
        this(r3, yz6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + bx4Var;
        String str2 = bx4Var.t;
        StringBuilder l = w50.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public tz6(String str, Throwable th, String str2, boolean z, sz6 sz6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = sz6Var;
        this.d = str3;
    }
}
