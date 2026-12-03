// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class rdc {
    public static final iu5 a = new iu5("UNDEFINED");
    public static final iu5 b = new iu5("REUSABLE_CLAIMED");

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(jg4.y(obj.getClass().getName(), " cannot be cast to ", dn9.k(i, "kotlin.jvm.functions.Function")));
        pv5.d(classCastException, rdc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof bv4) {
            if ((obj instanceof kv4 ? ((kv4) obj).getArity() : obj instanceof ku4 ? 0 : obj instanceof mu4 ? 1 : obj instanceof av4 ? 2 : obj instanceof cv4 ? 3 : -1) == i) {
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
        Throwable a2 = sj9.a(obj);
        Object or2Var = a2 == null ? obj : new or2(a2, false);
        if (mz2Var.d(xy2Var.getContext())) {
            zq3Var.f = or2Var;
            zq3Var.c = 1;
            mz2Var.c(xy2Var.getContext(), zq3Var);
            return;
        }
        a74 a3 = axb.a();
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
            bz5 bz5Var = (bz5) xy2Var.getContext().get(kj5.c);
            if (bz5Var == null || bz5Var.isActive()) {
                Object obj2 = zq3Var.h;
                jz2 context = xy2Var.getContext();
                Object c = xod.c(context, obj2);
                yec c2 = c != xod.a ? pke.c(xy2Var, context, c) : null;
                try {
                    xy2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        xod.a(context, c);
                    }
                }
            } else {
                zq3Var.resumeWith(k4f.a(bz5Var.getCancellationException()));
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
