// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class hgc {
    public static final sv2 a = new sv2("UNDEFINED", (byte) 3);
    public static final sv2 b = new sv2("REUSABLE_CLAIMED", (byte) 3);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(bh4.y(obj.getClass().getName(), " cannot be cast to ", op9.k(i, "kotlin.jvm.functions.Function")));
        hx5.d(classCastException, hgc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof uv4) {
            if ((obj instanceof dw4 ? ((dw4) obj).getArity() : obj instanceof dv4 ? 0 : obj instanceof fv4 ? 1 : obj instanceof tv4 ? 2 : obj instanceof vv4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(gz2 gz2Var, Object obj) {
        if (!(gz2Var instanceof ir3)) {
            gz2Var.resumeWith(obj);
            return;
        }
        ir3 ir3Var = (ir3) gz2Var;
        wz2 wz2Var = ir3Var.d;
        hz2 hz2Var = ir3Var.e;
        Throwable a2 = dm9.a(obj);
        Object yr2Var = a2 == null ? obj : new yr2(a2, false);
        if (wz2Var.d(hz2Var.getContext())) {
            ir3Var.f = yr2Var;
            ir3Var.c = 1;
            wz2Var.c(hz2Var.getContext(), ir3Var);
            return;
        }
        i74 a3 = rzb.a();
        if (a3.c >= 4294967296L) {
            ir3Var.f = yr2Var;
            ir3Var.c = 1;
            jt jtVar = a3.e;
            if (jtVar == null) {
                jtVar = new jt();
                a3.e = jtVar;
            }
            jtVar.addLast(ir3Var);
            return;
        }
        a3.g(true);
        try {
            v06 v06Var = (v06) hz2Var.getContext().get(dl5.c);
            if (v06Var == null || v06Var.isActive()) {
                Object obj2 = ir3Var.h;
                tz2 context = hz2Var.getContext();
                Object c = jrd.c(context, obj2);
                ohc c2 = c != jrd.a ? cne.c(hz2Var, context, c) : null;
                try {
                    hz2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        jrd.a(context, c);
                    }
                }
            } else {
                ir3Var.resumeWith(f7f.a(v06Var.getCancellationException()));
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
