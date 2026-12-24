// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p07 extends Exception {
    public final String a;
    public final boolean b;
    public final o07 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p07(ix4 ix4Var, u07 u07Var, boolean z, int i) {
        this(r3, u07Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + ix4Var;
        String str2 = ix4Var.t;
        StringBuilder l = y50.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public p07(String str, Throwable th, String str2, boolean z, o07 o07Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = o07Var;
        this.d = str3;
    }
}
