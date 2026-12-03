// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g70 implements wv7 {
    public static final g70 a = new g70();
    public static final kd4 b = kd4.c("processName");
    public static final kd4 c = kd4.c("pid");
    public static final kd4 d = kd4.c("importance");
    public static final kd4 e = kd4.c("defaultProcess");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        n13 n13Var = (n13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, ((aa0) n13Var).a);
        aa0 aa0Var = (aa0) n13Var;
        xv7Var.e(c, aa0Var.b);
        xv7Var.e(d, aa0Var.c);
        xv7Var.d(e, aa0Var.d);
    }
}
