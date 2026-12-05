// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class gfc {
    public static final ct8 a;
    public static final ct8 b;

    static {
        byte b2 = 19;
        a = new ct8("UNDEFINED", b2);
        b = new ct8("REUSABLE_CLAIMED", b2);
    }

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(wx6.o(obj.getClass().getName(), " cannot be cast to ", io9.j(i, "kotlin.jvm.functions.Function")));
        yv5.d(classCastException, gfc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof kv4) {
            if ((obj instanceof tv4 ? ((tv4) obj).getArity() : obj instanceof tu4 ? 0 : obj instanceof vu4 ? 1 : obj instanceof jv4 ? 2 : obj instanceof lv4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(wy2 wy2Var, Object obj) {
        if (!(wy2Var instanceof ar3)) {
            wy2Var.resumeWith(obj);
            return;
        }
        ar3 ar3Var = (ar3) wy2Var;
        mz2 mz2Var = ar3Var.d;
        xy2 xy2Var = ar3Var.e;
        Throwable a2 = yk9.a(obj);
        Object pr2Var = a2 == null ? obj : new pr2(a2, false);
        if (mz2Var.d(xy2Var.getContext())) {
            ar3Var.f = pr2Var;
            ar3Var.c = 1;
            mz2Var.c(xy2Var.getContext(), ar3Var);
            return;
        }
        a74 a3 = qyb.a();
        if (a3.c >= 4294967296L) {
            ar3Var.f = pr2Var;
            ar3Var.c = 1;
            xs xsVar = a3.e;
            if (xsVar == null) {
                xsVar = new xs();
                a3.e = xsVar;
            }
            xsVar.addLast(ar3Var);
            return;
        }
        a3.g(true);
        try {
            mz5 mz5Var = (mz5) xy2Var.getContext().get(tj5.c);
            if (mz5Var == null || mz5Var.isActive()) {
                Object obj2 = ar3Var.h;
                jz2 context = xy2Var.getContext();
                Object c = mqd.c(context, obj2);
                ngc c2 = c != mqd.a ? dme.c(xy2Var, context, c) : null;
                try {
                    xy2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        mqd.a(context, c);
                    }
                }
            } else {
                ar3Var.resumeWith(e6f.a(mz5Var.getCancellationException()));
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
