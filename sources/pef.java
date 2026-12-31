// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class pef {
    public static final xt2 a = new xt2("UNDEFINED", (byte) 4);
    public static final xt2 b = new xt2("REUSABLE_CLAIMED", (byte) 4);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(zo6.o(obj.getClass().getName(), " cannot be cast to ", loa.k(i, "kotlin.jvm.functions.Function")));
        lv5.e(classCastException, pef.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof wu4) {
            if ((obj instanceof fv4 ? ((fv4) obj).getArity() : obj instanceof fu4 ? 0 : obj instanceof hu4 ? 1 : obj instanceof vu4 ? 2 : obj instanceof xu4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(hx2 hx2Var, Object obj) {
        if (!(hx2Var instanceof yq3)) {
            hx2Var.resumeWith(obj);
            return;
        }
        yq3 yq3Var = (yq3) hx2Var;
        xx2 xx2Var = yq3Var.d;
        ix2 ix2Var = yq3Var.e;
        Throwable a2 = pi9.a(obj);
        Object fq2Var = a2 == null ? obj : new fq2(a2, false);
        if (xx2Var.e(ix2Var.getContext())) {
            yq3Var.f = fq2Var;
            yq3Var.c = 1;
            xx2Var.d(ix2Var.getContext(), yq3Var);
            return;
        }
        f64 a3 = yxe.a();
        if (a3.c >= 4294967296L) {
            yq3Var.f = fq2Var;
            yq3Var.c = 1;
            wt wtVar = a3.e;
            if (wtVar == null) {
                wtVar = new wt();
                a3.e = wtVar;
            }
            wtVar.addLast(yq3Var);
            return;
        }
        a3.j(true);
        try {
            xy5 xy5Var = (xy5) ix2Var.getContext().get(fk7.c);
            if (xy5Var == null || xy5Var.isActive()) {
                Object obj2 = yq3Var.h;
                ux2 context = ix2Var.getContext();
                Object c = hrg.c(context, obj2);
                wff c2 = c != hrg.a ? sqh.c(ix2Var, context, c) : null;
                try {
                    ix2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        hrg.a(context, c);
                    }
                }
            } else {
                yq3Var.resumeWith(x7i.a(xy5Var.getCancellationException()));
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
