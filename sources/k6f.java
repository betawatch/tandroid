// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class k6f {
    public static final mv2 a = new mv2("UNDEFINED", (byte) 3);
    public static final mv2 b = new mv2("REUSABLE_CLAIMED", (byte) 3);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(zt6.o(obj.getClass().getName(), " cannot be cast to ", mob.j(i, "kotlin.jvm.functions.Function")));
        vy5.e(classCastException, k6f.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof mx4) {
            if ((obj instanceof vx4 ? ((vx4) obj).getArity() : obj instanceof vw4 ? 0 : obj instanceof xw4 ? 1 : obj instanceof lx4 ? 2 : obj instanceof nx4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(wy2 wy2Var, Object obj) {
        if (!(wy2Var instanceof os3)) {
            wy2Var.resumeWith(obj);
            return;
        }
        os3 os3Var = (os3) wy2Var;
        mz2 mz2Var = os3Var.d;
        xy2 xy2Var = os3Var.e;
        Throwable a2 = co9.a(obj);
        Object vr2Var = a2 == null ? obj : new vr2(a2, false);
        if (mz2Var.e(xy2Var.getContext())) {
            os3Var.f = vr2Var;
            os3Var.c = 1;
            mz2Var.d(xy2Var.getContext(), os3Var);
            return;
        }
        g84 a3 = cpe.a();
        if (a3.c >= 4294967296L) {
            os3Var.f = vr2Var;
            os3Var.c = 1;
            vt vtVar = a3.e;
            if (vtVar == null) {
                vtVar = new vt();
                a3.e = vtVar;
            }
            vtVar.addLast(os3Var);
            return;
        }
        a3.j(true);
        try {
            i26 i26Var = (i26) xy2Var.getContext().get(lo7.b);
            if (i26Var == null || i26Var.isActive()) {
                Object obj2 = os3Var.h;
                jz2 context = xy2Var.getContext();
                Object c = ojg.c(context, obj2);
                r7f c2 = c != ojg.a ? qhh.c(xy2Var, context, c) : null;
                try {
                    xy2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        ojg.a(context, c);
                    }
                }
            } else {
                os3Var.resumeWith(wzh.a(i26Var.getCancellationException()));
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
