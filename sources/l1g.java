// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class l1g {
    public static final lv2 a = new lv2("UNDEFINED", (byte) 3);
    public static final lv2 b = new lv2("REUSABLE_CLAIMED", (byte) 3);

    public static final void a(uy2 uy2Var, Object obj) {
        if (!(uy2Var instanceof ns3)) {
            uy2Var.resumeWith(obj);
            return;
        }
        ns3 ns3Var = (ns3) uy2Var;
        kz2 kz2Var = ns3Var.d;
        vy2 vy2Var = ns3Var.e;
        Throwable a2 = jm9.a(obj);
        Object ur2Var = a2 == null ? obj : new ur2(a2, false);
        if (kz2Var.e(vy2Var.getContext())) {
            ns3Var.f = ur2Var;
            ns3Var.c = 1;
            kz2Var.d(vy2Var.getContext(), ns3Var);
            return;
        }
        f84 a3 = eme.a();
        if (a3.c >= 4294967296L) {
            ns3Var.f = ur2Var;
            ns3Var.c = 1;
            vt vtVar = a3.e;
            if (vtVar == null) {
                vtVar = new vt();
                a3.e = vtVar;
            }
            vtVar.addLast(ns3Var);
            return;
        }
        a3.j(true);
        try {
            h26 h26Var = (h26) vy2Var.getContext().get(gn7.b);
            if (h26Var == null || h26Var.isActive()) {
                Object obj2 = ns3Var.h;
                hz2 context = vy2Var.getContext();
                Object c = wfg.c(context, obj2);
                a4f c2 = c != wfg.a ? xdh.c(vy2Var, context, c) : null;
                try {
                    vy2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        wfg.a(context, c);
                    }
                }
            } else {
                ns3Var.resumeWith(gwh.a(h26Var.getCancellationException()));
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
