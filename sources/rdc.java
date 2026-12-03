// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class rdc {
    public static final ju5 a = new ju5("UNDEFINED");
    public static final ju5 b = new ju5("REUSABLE_CLAIMED");

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(en4.x(obj.getClass().getName(), " cannot be cast to ", ep9.j(i, "kotlin.jvm.functions.Function")));
        qv5.d(classCastException, rdc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof cv4) {
            if ((obj instanceof lv4 ? ((lv4) obj).getArity() : obj instanceof lu4 ? 0 : obj instanceof nu4 ? 1 : obj instanceof bv4 ? 2 : obj instanceof dv4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(xy2 xy2Var, Object obj) {
        if (!(xy2Var instanceof ar3)) {
            xy2Var.resumeWith(obj);
            return;
        }
        ar3 ar3Var = (ar3) xy2Var;
        nz2 nz2Var = ar3Var.d;
        yy2 yy2Var = ar3Var.e;
        Throwable a2 = sj9.a(obj);
        Object pr2Var = a2 == null ? obj : new pr2(a2, false);
        if (nz2Var.d(yy2Var.getContext())) {
            ar3Var.f = pr2Var;
            ar3Var.c = 1;
            nz2Var.c(yy2Var.getContext(), ar3Var);
            return;
        }
        b74 a3 = zwb.a();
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
            cz5 cz5Var = (cz5) yy2Var.getContext().get(lj5.c);
            if (cz5Var == null || cz5Var.isActive()) {
                Object obj2 = ar3Var.h;
                kz2 context = yy2Var.getContext();
                Object c = wod.c(context, obj2);
                yec c2 = c != wod.a ? oke.c(yy2Var, context, c) : null;
                try {
                    yy2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        wod.a(context, c);
                    }
                }
            } else {
                ar3Var.resumeWith(j4f.a(cz5Var.getCancellationException()));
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
