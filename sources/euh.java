// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class euh {
    public static final void a(rb1 rb1Var, iw2 iw2Var, boolean z) {
        Object r = rb1Var.r();
        Throwable f = rb1Var.f(r);
        Object te9Var = f != null ? new te9(f) : rb1Var.g(r);
        if (!z) {
            iw2Var.resumeWith(te9Var);
            return;
        }
        iw2Var.getClass();
        pp3 pp3Var = (pp3) iw2Var;
        jw2 jw2Var = pp3Var.e;
        Object obj = pp3Var.h;
        uw2 context = jw2Var.getContext();
        Object c = arg.c(context, obj);
        vff c2 = c != arg.a ? oqh.c(jw2Var, context, c) : null;
        try {
            jw2Var.resumeWith(te9Var);
            if (c2 == null || c2.S()) {
                arg.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                arg.a(context, c);
            }
            throw th;
        }
    }
}
