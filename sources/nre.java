// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class nre {
    public static final void a(bc1 bc1Var, bz2 bz2Var, boolean z) {
        Object r = bc1Var.r();
        Throwable f = bc1Var.f(r);
        Object il9Var = f != null ? new il9(f) : bc1Var.g(r);
        if (!z) {
            bz2Var.resumeWith(il9Var);
            return;
        }
        bz2Var.getClass();
        fr3 fr3Var = (fr3) bz2Var;
        cz2 cz2Var = fr3Var.e;
        Object obj = fr3Var.h;
        oz2 context = cz2Var.getContext();
        Object c = qqd.c(context, obj);
        ugc c2 = c != qqd.a ? jme.c(cz2Var, context, c) : null;
        try {
            cz2Var.resumeWith(il9Var);
            if (c2 == null || c2.S()) {
                qqd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                qqd.a(context, c);
            }
            throw th;
        }
    }
}
