// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc8 implements jkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc8 b;
    public final /* synthetic */ bd8 c;

    public /* synthetic */ qc8(yc8 yc8Var, bd8 bd8Var, byte b) {
        this.a = b;
        this.b = yc8Var;
        this.c = bd8Var;
    }

    @Override // jkc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        bd8 bd8Var = this.c;
        yc8 yc8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                long currentTimeMillis = System.currentTimeMillis();
                dd8 dd8Var = yc8Var.x;
                f40 f40Var = dd8Var.m2;
                ckb ckbVar = (ckb) f40Var.c;
                if (ckbVar != null) {
                    ckbVar.firstFrameRendered = false;
                    f40Var.a = false;
                    ckbVar.setOnReadyListener(new pb8(runnable, currentTimeMillis, (byte) 1));
                    ((ujb) dd8Var.q1).g(false);
                    g99 g99Var = dd8Var.W;
                    if (g99Var != null) {
                        g99Var.setAnimation(bd8Var.u);
                    }
                    if (dd8Var.r2 > 0 && l.longValue() > dd8Var.r2 - 1400) {
                        l = 0L;
                    }
                    dd8Var.I0(l.longValue(), true);
                    dd8Var.t3 = false;
                    ul.f3(runnable, 400L);
                    if (bool.booleanValue()) {
                        dd8Var.W0(false);
                        break;
                    }
                } else {
                    ((ujb) dd8Var.q1).g(false);
                    dd8Var.setActive(true);
                    dd8Var.t3 = false;
                    dd8Var.I0 = new ev2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        dd8Var.W0(false);
                    }
                    ul.f3(runnable, 400L);
                    break;
                }
                break;
            default:
                Long l2 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                long currentTimeMillis2 = System.currentTimeMillis();
                dd8 dd8Var2 = yc8Var.x;
                f40 f40Var2 = dd8Var2.m2;
                ckb ckbVar2 = (ckb) f40Var2.c;
                if (ckbVar2 != null) {
                    ckbVar2.firstFrameRendered = false;
                    f40Var2.a = false;
                    ckbVar2.setOnReadyListener(new pb8(runnable2, currentTimeMillis2, (byte) 2));
                    ((ujb) dd8Var2.q1).g(false);
                    g99 g99Var2 = dd8Var2.W;
                    if (g99Var2 != null) {
                        g99Var2.setAnimation(bd8Var.u);
                    }
                    if (dd8Var2.r2 > 0 && l2.longValue() > dd8Var2.r2 - 1400) {
                        l2 = 0L;
                    }
                    dd8Var2.I0(l2.longValue(), true);
                    dd8Var2.t3 = false;
                    ul.f3(runnable2, 400L);
                    if (bool2.booleanValue()) {
                        dd8Var2.W0(false);
                        break;
                    }
                } else {
                    ((ujb) dd8Var2.q1).g(false);
                    dd8Var2.setActive(true);
                    dd8Var2.t3 = false;
                    dd8Var2.I0 = new ev2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        dd8Var2.W0(false);
                    }
                    ul.f3(runnable2, 400L);
                    break;
                }
                break;
        }
    }
}
