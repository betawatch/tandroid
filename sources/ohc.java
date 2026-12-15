// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ohc {
    public static final vk9 a = new vk9("UNDEFINED", (byte) 1);
    public static final vk9 b = new vk9("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(go4.x(obj.getClass().getName(), " cannot be cast to ", ms9.j(i, "kotlin.jvm.functions.Function")));
        by5.d(classCastException, ohc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof fw4) {
            if ((obj instanceof ow4 ? ((ow4) obj).getArity() : obj instanceof ov4 ? 0 : obj instanceof qv4 ? 1 : obj instanceof ew4 ? 2 : obj instanceof gw4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(qz2 qz2Var, Object obj) {
        if (!(qz2Var instanceof vr3)) {
            qz2Var.resumeWith(obj);
            return;
        }
        vr3 vr3Var = (vr3) qz2Var;
        g03 g03Var = vr3Var.d;
        rz2 rz2Var = vr3Var.e;
        Throwable a2 = zm9.a(obj);
        Object js2Var = a2 == null ? obj : new js2(a2, false);
        if (g03Var.d(rz2Var.getContext())) {
            vr3Var.f = js2Var;
            vr3Var.c = 1;
            g03Var.c(rz2Var.getContext(), vr3Var);
            return;
        }
        v74 a3 = d1c.a();
        if (a3.c >= 4294967296L) {
            vr3Var.f = js2Var;
            vr3Var.c = 1;
            kt ktVar = a3.e;
            if (ktVar == null) {
                ktVar = new kt();
                a3.e = ktVar;
            }
            ktVar.addLast(vr3Var);
            return;
        }
        a3.g(true);
        try {
            p16 p16Var = (p16) rz2Var.getContext().get(xl5.c);
            if (p16Var == null || p16Var.isActive()) {
                Object obj2 = vr3Var.h;
                d03 context = rz2Var.getContext();
                Object c = usd.c(context, obj2);
                wic c2 = c != usd.a ? toe.c(rz2Var, context, c) : null;
                try {
                    rz2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        usd.a(context, c);
                    }
                }
            } else {
                vr3Var.resumeWith(q8f.a(p16Var.getCancellationException()));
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
