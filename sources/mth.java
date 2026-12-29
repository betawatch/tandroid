// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class mth {
    public static final void a(jz2 jz2Var) {
        i26 i26Var = (i26) jz2Var.get(lo7.b);
        if (i26Var != null && !i26Var.isActive()) {
            throw i26Var.getCancellationException();
        }
    }

    public static final i26 b(jz2 jz2Var) {
        i26 i26Var = (i26) jz2Var.get(lo7.b);
        if (i26Var != null) {
            return i26Var;
        }
        wa5.j(jz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final us3 c(i26 i26Var, boolean z, m26 m26Var) {
        return i26Var instanceof w26 ? ((w26) i26Var).z(z, m26Var) : i26Var.invokeOnCompletion(m26Var.k(), z, new l26(1, m26Var, m26.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}
