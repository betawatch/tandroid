// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h20 extends Exception {
    public final int a;
    public final boolean b;

    public h20(int i, boolean z) {
        super(dja.j(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
