// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class tac {
    public static final ky5 a = new ky5("UNDEFINED", (byte) 1);
    public static final ky5 b = new ky5("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(te4.y(obj.getClass().getName(), " cannot be cast to ", mk9.k(i, "kotlin.jvm.functions.Function")));
        pt5.d(classCastException, tac.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof lt4) {
            if ((obj instanceof ut4 ? ((ut4) obj).getArity() : obj instanceof us4 ? 0 : obj instanceof ws4 ? 1 : obj instanceof kt4 ? 2 : obj instanceof mt4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(fy2 fy2Var, Object obj) {
        if (!(fy2Var instanceof fq3)) {
            fy2Var.resumeWith(obj);
            return;
        }
        fq3 fq3Var = (fq3) fy2Var;
        vy2 vy2Var = fq3Var.d;
        gy2 gy2Var = fq3Var.e;
        Throwable a2 = bh9.a(obj);
        Object er2Var = a2 == null ? obj : new er2(a2, false);
        if (vy2Var.d(gy2Var.getContext())) {
            fq3Var.f = er2Var;
            fq3Var.c = 1;
            vy2Var.c(gy2Var.getContext(), fq3Var);
            return;
        }
        d64 a3 = fub.a();
        if (a3.c >= 4294967296L) {
            fq3Var.f = er2Var;
            fq3Var.c = 1;
            lt ltVar = a3.e;
            if (ltVar == null) {
                ltVar = new lt();
                a3.e = ltVar;
            }
            ltVar.addLast(fq3Var);
            return;
        }
        a3.g(true);
        try {
            ax5 ax5Var = (ax5) gy2Var.getContext().get(jh5.c);
            if (ax5Var == null || ax5Var.isActive()) {
                Object obj2 = fq3Var.h;
                sy2 context = gy2Var.getContext();
                Object c = lld.c(context, obj2);
                acc c2 = c != lld.a ? wge.c(gy2Var, context, c) : null;
                try {
                    gy2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        lld.a(context, c);
                    }
                }
            } else {
                fq3Var.resumeWith(w0f.a(ax5Var.getCancellationException()));
            }
            while (a3.i()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
