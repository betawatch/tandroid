// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kw4 {
    public final et4 a;
    public final long b;

    public kw4(et4 et4Var, long j) {
        wyh.e("format colorInfo must be set", et4Var.L != null);
        int i = et4Var.A;
        wyh.c(i, "format width must be positive, but is: %s", i > 0);
        int i2 = et4Var.B;
        wyh.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = et4Var;
        this.b = j;
    }
}
