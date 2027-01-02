// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ath {
    public static final Object a(long j, iw2 iw2Var) {
        if (j > 0) {
            rb1 rb1Var = new rb1(1, f1i.a(iw2Var));
            rb1Var.s();
            if (j < Long.MAX_VALUE) {
                b(rb1Var.e).b(j, rb1Var);
            }
            Object q = rb1Var.q();
            if (q == dx2.a) {
                return q;
            }
        }
        return egf.a;
    }

    public static final me3 b(uw2 uw2Var) {
        sw2 sw2Var = uw2Var.get(fh5.b);
        me3 me3Var = sw2Var instanceof me3 ? (me3) sw2Var : null;
        return me3Var == null ? xa3.a : me3Var;
    }
}
