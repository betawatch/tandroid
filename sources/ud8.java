// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ud8 implements dlc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de8 b;
    public final /* synthetic */ ge8 c;

    public /* synthetic */ ud8(de8 de8Var, ge8 ge8Var, byte b) {
        this.a = b;
        this.b = de8Var;
        this.c = ge8Var;
    }

    @Override // dlc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ge8 ge8Var = this.c;
        de8 de8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                long currentTimeMillis = System.currentTimeMillis();
                ie8 ie8Var = de8Var.x;
                k40 k40Var = ie8Var.m2;
                ykb ykbVar = (ykb) k40Var.c;
                if (ykbVar != null) {
                    ykbVar.firstFrameRendered = false;
                    k40Var.a = false;
                    ykbVar.setOnReadyListener(new uc8(runnable, currentTimeMillis, (byte) 1));
                    ((qkb) ie8Var.q1).g(false);
                    la9 la9Var = ie8Var.W;
                    if (la9Var != null) {
                        la9Var.setAnimation(ge8Var.u);
                    }
                    if (ie8Var.r2 > 0 && l.longValue() > ie8Var.r2 - 1400) {
                        l = 0L;
                    }
                    ie8Var.I0(l.longValue(), true);
                    ie8Var.t3 = false;
                    bm.g3(runnable, 400L);
                    if (bool.booleanValue()) {
                        ie8Var.W0(false);
                        break;
                    }
                } else {
                    ((qkb) ie8Var.q1).g(false);
                    ie8Var.setActive(true);
                    ie8Var.t3 = false;
                    ie8Var.I0 = new jv2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        ie8Var.W0(false);
                    }
                    bm.g3(runnable, 400L);
                    break;
                }
                break;
            default:
                Long l2 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                long currentTimeMillis2 = System.currentTimeMillis();
                ie8 ie8Var2 = de8Var.x;
                k40 k40Var2 = ie8Var2.m2;
                ykb ykbVar2 = (ykb) k40Var2.c;
                if (ykbVar2 != null) {
                    ykbVar2.firstFrameRendered = false;
                    k40Var2.a = false;
                    ykbVar2.setOnReadyListener(new uc8(runnable2, currentTimeMillis2, (byte) 2));
                    ((qkb) ie8Var2.q1).g(false);
                    la9 la9Var2 = ie8Var2.W;
                    if (la9Var2 != null) {
                        la9Var2.setAnimation(ge8Var.u);
                    }
                    if (ie8Var2.r2 > 0 && l2.longValue() > ie8Var2.r2 - 1400) {
                        l2 = 0L;
                    }
                    ie8Var2.I0(l2.longValue(), true);
                    ie8Var2.t3 = false;
                    bm.g3(runnable2, 400L);
                    if (bool2.booleanValue()) {
                        ie8Var2.W0(false);
                        break;
                    }
                } else {
                    ((qkb) ie8Var2.q1).g(false);
                    ie8Var2.setActive(true);
                    ie8Var2.t3 = false;
                    ie8Var2.I0 = new jv2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        ie8Var2.W0(false);
                    }
                    bm.g3(runnable2, 400L);
                    break;
                }
                break;
        }
    }
}
