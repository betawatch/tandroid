// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class md8 implements ukc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud8 b;
    public final /* synthetic */ xd8 c;

    public /* synthetic */ md8(ud8 ud8Var, xd8 xd8Var, byte b) {
        this.a = b;
        this.b = ud8Var;
        this.c = xd8Var;
    }

    @Override // ukc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        xd8 xd8Var = this.c;
        ud8 ud8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                long currentTimeMillis = System.currentTimeMillis();
                zd8 zd8Var = ud8Var.x;
                k40 k40Var = zd8Var.m2;
                tkb tkbVar = (tkb) k40Var.c;
                if (tkbVar != null) {
                    tkbVar.firstFrameRendered = false;
                    k40Var.a = false;
                    tkbVar.setOnReadyListener(new lc8(runnable, currentTimeMillis, (byte) 1));
                    ((lkb) zd8Var.q1).g(false);
                    ca9 ca9Var = zd8Var.W;
                    if (ca9Var != null) {
                        ca9Var.setAnimation(xd8Var.u);
                    }
                    if (zd8Var.r2 > 0 && l.longValue() > zd8Var.r2 - 1400) {
                        l = 0L;
                    }
                    zd8Var.I0(l.longValue(), true);
                    zd8Var.t3 = false;
                    am.g3(runnable, 400L);
                    if (bool.booleanValue()) {
                        zd8Var.W0(false);
                        break;
                    }
                } else {
                    ((lkb) zd8Var.q1).g(false);
                    zd8Var.setActive(true);
                    zd8Var.t3 = false;
                    zd8Var.I0 = new hv2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        zd8Var.W0(false);
                    }
                    am.g3(runnable, 400L);
                    break;
                }
                break;
            default:
                Long l2 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                long currentTimeMillis2 = System.currentTimeMillis();
                zd8 zd8Var2 = ud8Var.x;
                k40 k40Var2 = zd8Var2.m2;
                tkb tkbVar2 = (tkb) k40Var2.c;
                if (tkbVar2 != null) {
                    tkbVar2.firstFrameRendered = false;
                    k40Var2.a = false;
                    tkbVar2.setOnReadyListener(new lc8(runnable2, currentTimeMillis2, (byte) 2));
                    ((lkb) zd8Var2.q1).g(false);
                    ca9 ca9Var2 = zd8Var2.W;
                    if (ca9Var2 != null) {
                        ca9Var2.setAnimation(xd8Var.u);
                    }
                    if (zd8Var2.r2 > 0 && l2.longValue() > zd8Var2.r2 - 1400) {
                        l2 = 0L;
                    }
                    zd8Var2.I0(l2.longValue(), true);
                    zd8Var2.t3 = false;
                    am.g3(runnable2, 400L);
                    if (bool2.booleanValue()) {
                        zd8Var2.W0(false);
                        break;
                    }
                } else {
                    ((lkb) zd8Var2.q1).g(false);
                    zd8Var2.setActive(true);
                    zd8Var2.t3 = false;
                    zd8Var2.I0 = new hv2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        zd8Var2.W0(false);
                    }
                    am.g3(runnable2, 400L);
                    break;
                }
                break;
        }
    }
}
