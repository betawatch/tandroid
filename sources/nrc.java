// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class nrc {
    public static final a36 a = new a36("UNDEFINED", (byte) 2);
    public static final a36 b = new a36("REUSABLE_CLAIMED", (byte) 2);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(jz6.n(obj.getClass().getName(), " cannot be cast to ", bxb.i(i, "kotlin.jvm.functions.Function")));
        n46.d(classCastException, nrc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof p15) {
            if ((obj instanceof y15 ? ((y15) obj).getArity() : obj instanceof y05 ? 0 : obj instanceof a15 ? 1 : obj instanceof o15 ? 2 : obj instanceof q15 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(v13 v13Var, Object obj) {
        if (!(v13Var instanceof sv3)) {
            v13Var.resumeWith(obj);
            return;
        }
        sv3 sv3Var = (sv3) v13Var;
        l23 l23Var = sv3Var.d;
        w13 w13Var = sv3Var.e;
        Throwable a2 = uu9.a(obj);
        Object pu2Var = a2 == null ? obj : new pu2(a2, false);
        if (l23Var.e(w13Var.getContext())) {
            sv3Var.f = pu2Var;
            sv3Var.c = 1;
            l23Var.d(w13Var.getContext(), sv3Var);
            return;
        }
        zb4 a3 = mac.a();
        if (a3.c >= 4294967296L) {
            sv3Var.f = pu2Var;
            sv3Var.c = 1;
            lu luVar = a3.e;
            if (luVar == null) {
                luVar = new lu();
                a3.e = luVar;
            }
            luVar.addLast(sv3Var);
            return;
        }
        a3.j(true);
        try {
            e86 e86Var = (e86) w13Var.getContext().get(zt7.b);
            if (e86Var == null || e86Var.isActive()) {
                Object obj2 = sv3Var.h;
                i23 context = w13Var.getContext();
                Object c = y4e.c(context, obj2);
                vsc c2 = c != y4e.a ? w1f.c(w13Var, context, c) : null;
                try {
                    w13Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        y4e.a(context, c);
                    }
                }
            } else {
                sv3Var.resumeWith(blf.a(e86Var.getCancellationException()));
            }
            while (a3.m()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
