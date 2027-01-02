// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class u15 {
    public static final u15 b = new u15(-1);
    public final int a;

    public u15(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            ld6.l("height must be positive or -1");
            throw null;
        }
    }
}
