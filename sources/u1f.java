// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class u1f {
    public static final void a(d03 d03Var) {
        s16 s16Var = (s16) d03Var.get(am5.c);
        if (s16Var != null && !s16Var.isActive()) {
            throw s16Var.getCancellationException();
        }
    }

    public static final s16 b(d03 d03Var) {
        s16 s16Var = (s16) d03Var.get(am5.c);
        if (s16Var != null) {
            return s16Var;
        }
        h95.j(d03Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final es3 c(s16 s16Var, boolean z, w16 w16Var) {
        return s16Var instanceof g26 ? ((g26) s16Var).z(z, w16Var) : s16Var.invokeOnCompletion(w16Var.k(), z, new v16(1, w16Var, w16.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}
