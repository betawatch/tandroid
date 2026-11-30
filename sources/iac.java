// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class iac {
    public static final px5 a = new px5("UNDEFINED", (byte) 1);
    public static final px5 b = new px5("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(me4.y(obj.getClass().getName(), " cannot be cast to ", ck9.k(i, "kotlin.jvm.functions.Function")));
        us5.d(classCastException, iac.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof gt4) {
            if ((obj instanceof pt4 ? ((pt4) obj).getArity() : obj instanceof ps4 ? 0 : obj instanceof rs4 ? 1 : obj instanceof ft4 ? 2 : obj instanceof ht4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(ix2 ix2Var, Object obj) {
        if (!(ix2Var instanceof ip3)) {
            ix2Var.resumeWith(obj);
            return;
        }
        ip3 ip3Var = (ip3) ix2Var;
        yx2 yx2Var = ip3Var.d;
        jx2 jx2Var = ip3Var.e;
        Throwable a2 = rg9.a(obj);
        Object hq2Var = a2 == null ? obj : new hq2(a2, false);
        if (yx2Var.d(jx2Var.getContext())) {
            ip3Var.f = hq2Var;
            ip3Var.c = 1;
            yx2Var.c(jx2Var.getContext(), ip3Var);
            return;
        }
        i54 a3 = stb.a();
        if (a3.c >= 4294967296L) {
            ip3Var.f = hq2Var;
            ip3Var.c = 1;
            ks ksVar = a3.e;
            if (ksVar == null) {
                ksVar = new ks();
                a3.e = ksVar;
            }
            ksVar.addLast(ip3Var);
            return;
        }
        a3.g(true);
        try {
            fw5 fw5Var = (fw5) jx2Var.getContext().get(og5.c);
            if (fw5Var == null || fw5Var.isActive()) {
                Object obj2 = ip3Var.h;
                vx2 context = jx2Var.getContext();
                Object c = ukd.c(context, obj2);
                pbc c2 = c != ukd.a ? d7e.c(jx2Var, context, c) : null;
                try {
                    jx2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        ukd.a(context, c);
                    }
                }
            } else {
                ip3Var.resumeWith(k0f.a(fw5Var.getCancellationException()));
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
