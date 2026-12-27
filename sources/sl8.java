// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sl8 implements bge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am8 b;
    public final /* synthetic */ dm8 c;

    public /* synthetic */ sl8(am8 am8Var, dm8 dm8Var, byte b) {
        this.a = b;
        this.b = am8Var;
        this.c = dm8Var;
    }

    @Override // bge
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        dm8 dm8Var = this.c;
        am8 am8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                long currentTimeMillis = System.currentTimeMillis();
                fm8 fm8Var = am8Var.x;
                s50 s50Var = fm8Var.q2;
                fvb fvbVar = (fvb) s50Var.c;
                if (fvbVar != null) {
                    fvbVar.firstFrameRendered = false;
                    s50Var.a = false;
                    fvbVar.setOnReadyListener(new rk8(runnable, currentTimeMillis, (byte) 1));
                    ((xub) fm8Var.u1).g(false);
                    ti9 ti9Var = fm8Var.d0;
                    if (ti9Var != null) {
                        ti9Var.setAnimation(dm8Var.u);
                    }
                    if (fm8Var.v2 > 0 && l.longValue() > fm8Var.v2 - 1400) {
                        l = 0L;
                    }
                    fm8Var.I0(l.longValue(), true);
                    fm8Var.x3 = false;
                    an.i3(runnable, 400L);
                    if (bool.booleanValue()) {
                        fm8Var.W0(false);
                        break;
                    }
                } else {
                    ((xub) fm8Var.u1).g(false);
                    fm8Var.setActive(true);
                    fm8Var.x3 = false;
                    fm8Var.M0 = new sx2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        fm8Var.W0(false);
                    }
                    an.i3(runnable, 400L);
                    break;
                }
                break;
            default:
                Long l2 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                long currentTimeMillis2 = System.currentTimeMillis();
                fm8 fm8Var2 = am8Var.x;
                s50 s50Var2 = fm8Var2.q2;
                fvb fvbVar2 = (fvb) s50Var2.c;
                if (fvbVar2 != null) {
                    fvbVar2.firstFrameRendered = false;
                    s50Var2.a = false;
                    fvbVar2.setOnReadyListener(new rk8(runnable2, currentTimeMillis2, (byte) 2));
                    ((xub) fm8Var2.u1).g(false);
                    ti9 ti9Var2 = fm8Var2.d0;
                    if (ti9Var2 != null) {
                        ti9Var2.setAnimation(dm8Var.u);
                    }
                    if (fm8Var2.v2 > 0 && l2.longValue() > fm8Var2.v2 - 1400) {
                        l2 = 0L;
                    }
                    fm8Var2.I0(l2.longValue(), true);
                    fm8Var2.x3 = false;
                    an.i3(runnable2, 400L);
                    if (bool2.booleanValue()) {
                        fm8Var2.W0(false);
                        break;
                    }
                } else {
                    ((xub) fm8Var2.u1).g(false);
                    fm8Var2.setActive(true);
                    fm8Var2.x3 = false;
                    fm8Var2.M0 = new sx2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        fm8Var2.W0(false);
                    }
                    an.i3(runnable2, 400L);
                    break;
                }
                break;
        }
    }
}
