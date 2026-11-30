// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class pbc {
    public static final sy5 a = new sy5("UNDEFINED", (byte) 1);
    public static final sy5 b = new sy5("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(uv6.o(obj.getClass().getName(), " cannot be cast to ", jl9.j(i, "kotlin.jvm.functions.Function")));
        xt5.d(classCastException, pbc.class.getName());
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

    public static final void c(kx2 kx2Var, Object obj) {
        if (!(kx2Var instanceof lp3)) {
            kx2Var.resumeWith(obj);
            return;
        }
        lp3 lp3Var = (lp3) kx2Var;
        ay2 ay2Var = lp3Var.d;
        lx2 lx2Var = lp3Var.e;
        Throwable a2 = yh9.a(obj);
        Object iq2Var = a2 == null ? obj : new iq2(a2, false);
        if (ay2Var.d(lx2Var.getContext())) {
            lp3Var.f = iq2Var;
            lp3Var.c = 1;
            ay2Var.c(lx2Var.getContext(), lp3Var);
            return;
        }
        k54 a3 = avb.a();
        if (a3.c >= 4294967296L) {
            lp3Var.f = iq2Var;
            lp3Var.c = 1;
            ks ksVar = a3.e;
            if (ksVar == null) {
                ksVar = new ks();
                a3.e = ksVar;
            }
            ksVar.addLast(lp3Var);
            return;
        }
        a3.g(true);
        try {
            ix5 ix5Var = (ix5) lx2Var.getContext().get(sh5.c);
            if (ix5Var == null || ix5Var.isActive()) {
                Object obj2 = lp3Var.h;
                xx2 context = lx2Var.getContext();
                Object c = smd.c(context, obj2);
                wcc c2 = c != smd.a ? iie.c(lx2Var, context, c) : null;
                try {
                    lx2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        smd.a(context, c);
                    }
                }
            } else {
                lp3Var.resumeWith(e2f.a(ix5Var.getCancellationException()));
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
