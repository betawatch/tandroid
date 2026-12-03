// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class q80 implements wv7 {
    public static final q80 a = new q80();
    public static final kd4 b = kd4.c("processName");
    public static final kd4 c = kd4.c("pid");
    public static final kd4 d = kd4.c("importance");
    public static final kd4 e = kd4.c("defaultProcess");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        tt8 tt8Var = (tt8) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, tt8Var.a);
        xv7Var.e(c, tt8Var.b);
        xv7Var.e(d, tt8Var.c);
        xv7Var.d(e, tt8Var.d);
    }
}
