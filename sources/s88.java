// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class s88 implements ujf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a98 b;
    public final /* synthetic */ d98 c;

    public /* synthetic */ s88(a98 a98Var, d98 d98Var, byte b) {
        this.a = b;
        this.b = a98Var;
        this.c = d98Var;
    }

    @Override // ujf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        d98 d98Var = this.c;
        a98 a98Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                long currentTimeMillis = System.currentTimeMillis();
                f98 f98Var = a98Var.x;
                x40 x40Var = f98Var.q2;
                u9b u9bVar = (u9b) x40Var.c;
                if (u9bVar != null) {
                    u9bVar.firstFrameRendered = false;
                    x40Var.a = false;
                    u9bVar.setOnReadyListener(new w78(runnable, currentTimeMillis, (byte) 1));
                    ((n9b) f98Var.u1).g(false);
                    p39 p39Var = f98Var.d0;
                    if (p39Var != null) {
                        p39Var.setAnimation(d98Var.u);
                    }
                    if (f98Var.v2 > 0 && l.longValue() > f98Var.v2 - 1400) {
                        l = 0L;
                    }
                    f98Var.I0(l.longValue(), true);
                    f98Var.x3 = false;
                    pm.i3(runnable, 400L);
                    if (bool.booleanValue()) {
                        f98Var.W0(false);
                        break;
                    }
                } else {
                    ((n9b) f98Var.u1).g(false);
                    f98Var.setActive(true);
                    f98Var.x3 = false;
                    f98Var.M0 = new ps2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        f98Var.W0(false);
                    }
                    pm.i3(runnable, 400L);
                    break;
                }
                break;
            default:
                Long l2 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                long currentTimeMillis2 = System.currentTimeMillis();
                f98 f98Var2 = a98Var.x;
                x40 x40Var2 = f98Var2.q2;
                u9b u9bVar2 = (u9b) x40Var2.c;
                if (u9bVar2 != null) {
                    u9bVar2.firstFrameRendered = false;
                    x40Var2.a = false;
                    u9bVar2.setOnReadyListener(new w78(runnable2, currentTimeMillis2, (byte) 2));
                    ((n9b) f98Var2.u1).g(false);
                    p39 p39Var2 = f98Var2.d0;
                    if (p39Var2 != null) {
                        p39Var2.setAnimation(d98Var.u);
                    }
                    if (f98Var2.v2 > 0 && l2.longValue() > f98Var2.v2 - 1400) {
                        l2 = 0L;
                    }
                    f98Var2.I0(l2.longValue(), true);
                    f98Var2.x3 = false;
                    pm.i3(runnable2, 400L);
                    if (bool2.booleanValue()) {
                        f98Var2.W0(false);
                        break;
                    }
                } else {
                    ((n9b) f98Var2.u1).g(false);
                    f98Var2.setActive(true);
                    f98Var2.x3 = false;
                    f98Var2.M0 = new ps2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        f98Var2.W0(false);
                    }
                    pm.i3(runnable2, 400L);
                    break;
                }
                break;
        }
    }
}
