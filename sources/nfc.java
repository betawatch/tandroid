// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class nfc {
    public static final xu5 a = new xu5("UNDEFINED");
    public static final xu5 b = new xu5("REUSABLE_CLAIMED");

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(xg4.y(obj.getClass().getName(), " cannot be cast to ", to9.k(i, "kotlin.jvm.functions.Function")));
        dw5.d(classCastException, nfc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof pv4) {
            if ((obj instanceof yv4 ? ((yv4) obj).getArity() : obj instanceof yu4 ? 0 : obj instanceof av4 ? 1 : obj instanceof ov4 ? 2 : obj instanceof qv4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(bz2 bz2Var, Object obj) {
        if (!(bz2Var instanceof fr3)) {
            bz2Var.resumeWith(obj);
            return;
        }
        fr3 fr3Var = (fr3) bz2Var;
        rz2 rz2Var = fr3Var.d;
        cz2 cz2Var = fr3Var.e;
        Throwable a2 = jl9.a(obj);
        Object tr2Var = a2 == null ? obj : new tr2(a2, false);
        if (rz2Var.d(cz2Var.getContext())) {
            fr3Var.f = tr2Var;
            fr3Var.c = 1;
            rz2Var.c(cz2Var.getContext(), fr3Var);
            return;
        }
        e74 a3 = xyb.a();
        if (a3.c >= 4294967296L) {
            fr3Var.f = tr2Var;
            fr3Var.c = 1;
            ct ctVar = a3.e;
            if (ctVar == null) {
                ctVar = new ct();
                a3.e = ctVar;
            }
            ctVar.addLast(fr3Var);
            return;
        }
        a3.g(true);
        try {
            rz5 rz5Var = (rz5) cz2Var.getContext().get(zj5.c);
            if (rz5Var == null || rz5Var.isActive()) {
                Object obj2 = fr3Var.h;
                oz2 context = cz2Var.getContext();
                Object c = qqd.c(context, obj2);
                ugc c2 = c != qqd.a ? jme.c(cz2Var, context, c) : null;
                try {
                    cz2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        qqd.a(context, c);
                    }
                }
            } else {
                fr3Var.resumeWith(i6f.a(rz5Var.getCancellationException()));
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
