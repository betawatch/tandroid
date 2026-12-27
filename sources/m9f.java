// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class m9f {
    public static final cy2 a = new cy2("UNDEFINED", (byte) 3);
    public static final cy2 b = new cy2("REUSABLE_CLAIMED", (byte) 3);

    public static final void a(o13 o13Var, Object obj) {
        if (!(o13Var instanceof nv3)) {
            o13Var.resumeWith(obj);
            return;
        }
        nv3 nv3Var = (nv3) o13Var;
        e23 e23Var = nv3Var.d;
        p13 p13Var = nv3Var.e;
        Throwable a2 = qu9.a(obj);
        Object iu2Var = a2 == null ? obj : new iu2(a2, false);
        if (e23Var.e(p13Var.getContext())) {
            nv3Var.f = iu2Var;
            nv3Var.c = 1;
            e23Var.d(p13Var.getContext(), nv3Var);
            return;
        }
        tb4 a3 = ptd.a();
        if (a3.c >= 4294967296L) {
            nv3Var.f = iu2Var;
            nv3Var.c = 1;
            ju juVar = a3.e;
            if (juVar == null) {
                juVar = new ju();
                a3.e = juVar;
            }
            juVar.addLast(nv3Var);
            return;
        }
        a3.j(true);
        try {
            x76 x76Var = (x76) p13Var.getContext().get(vt7.b);
            if (x76Var == null || x76Var.isActive()) {
                Object obj2 = nv3Var.h;
                b23 context = p13Var.getContext();
                Object c = bof.c(context, obj2);
                wbe c2 = c != bof.a ? hlg.c(p13Var, context, c) : null;
                try {
                    p13Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        bof.a(context, c);
                    }
                }
            } else {
                nv3Var.resumeWith(c4h.a(x76Var.getCancellationException()));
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
