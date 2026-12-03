// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class qdc {
    public static final hu5 a = new hu5("UNDEFINED");
    public static final hu5 b = new hu5("REUSABLE_CLAIMED");

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(ig4.y(obj.getClass().getName(), " cannot be cast to ", cn9.k(i, "kotlin.jvm.functions.Function")));
        ov5.d(classCastException, qdc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof av4) {
            if ((obj instanceof jv4 ? ((jv4) obj).getArity() : obj instanceof ju4 ? 0 : obj instanceof lu4 ? 1 : obj instanceof zu4 ? 2 : obj instanceof bv4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(wy2 wy2Var, Object obj) {
        if (!(wy2Var instanceof zq3)) {
            wy2Var.resumeWith(obj);
            return;
        }
        zq3 zq3Var = (zq3) wy2Var;
        mz2 mz2Var = zq3Var.d;
        xy2 xy2Var = zq3Var.e;
        Throwable a2 = rj9.a(obj);
        Object or2Var = a2 == null ? obj : new or2(a2, false);
        if (mz2Var.d(xy2Var.getContext())) {
            zq3Var.f = or2Var;
            zq3Var.c = 1;
            mz2Var.c(xy2Var.getContext(), zq3Var);
            return;
        }
        a74 a3 = zwb.a();
        if (a3.c >= 4294967296L) {
            zq3Var.f = or2Var;
            zq3Var.c = 1;
            ws wsVar = a3.e;
            if (wsVar == null) {
                wsVar = new ws();
                a3.e = wsVar;
            }
            wsVar.addLast(zq3Var);
            return;
        }
        a3.g(true);
        try {
            az5 az5Var = (az5) xy2Var.getContext().get(jj5.c);
            if (az5Var == null || az5Var.isActive()) {
                Object obj2 = zq3Var.h;
                jz2 context = xy2Var.getContext();
                Object c = wod.c(context, obj2);
                xec c2 = c != wod.a ? oke.c(xy2Var, context, c) : null;
                try {
                    xy2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        wod.a(context, c);
                    }
                }
            } else {
                zq3Var.resumeWith(j4f.a(az5Var.getCancellationException()));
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
