// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p86 {
    public static gt5 a(long j, Object obj) {
        gt5 gt5Var = (gt5) dhf.h(j, obj);
        if (((u3) gt5Var).a) {
            return gt5Var;
        }
        int size = gt5Var.size();
        iy8 h = ((iy8) gt5Var).h(size == 0 ? 10 : size << 1);
        dhf.o(j, obj, h);
        return h;
    }
}
