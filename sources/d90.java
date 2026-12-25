// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d90 implements k68 {
    public static final d90 a = new d90();
    public static final hj4 b = hj4.c("processName");
    public static final hj4 c = hj4.c("pid");
    public static final hj4 d = hj4.c("importance");
    public static final hj4 e = hj4.c("defaultProcess");

    @Override // la4
    public final void a(Object obj, Object obj2) {
        n43 n43Var = (n43) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, ((xb0) n43Var).a);
        xb0 xb0Var = (xb0) n43Var;
        l68Var.e(c, xb0Var.b);
        l68Var.e(d, xb0Var.c);
        l68Var.d(e, xb0Var.d);
    }
}
