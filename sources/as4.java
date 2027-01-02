// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class as4 {
    public final wo4 a;
    public final long b;

    public as4(wo4 wo4Var, long j) {
        d7i.e("format colorInfo must be set", wo4Var.L != null);
        int i = wo4Var.A;
        d7i.c(i, "format width must be positive, but is: %s", i > 0);
        int i2 = wo4Var.B;
        d7i.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = wo4Var;
        this.b = j;
    }
}
