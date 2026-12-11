// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class js6 extends Exception {
    public final String a;
    public final boolean b;
    public final is6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public js6(sr4 sr4Var, os6 os6Var, boolean z, int i) {
        this(r3, os6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + sr4Var;
        String str2 = sr4Var.t;
        StringBuilder l = j10.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public js6(String str, Throwable th, String str2, boolean z, is6 is6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = is6Var;
        this.d = str3;
    }
}
