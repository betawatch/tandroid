// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se8 implements wmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af8 b;
    public final /* synthetic */ df8 c;

    public /* synthetic */ se8(af8 af8Var, df8 df8Var, byte b) {
        this.a = b;
        this.b = af8Var;
        this.c = df8Var;
    }

    @Override // wmc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        df8 df8Var = this.c;
        af8 af8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                long currentTimeMillis = System.currentTimeMillis();
                ff8 ff8Var = af8Var.x;
                k40 k40Var = ff8Var.n2;
                pmb pmbVar = (pmb) k40Var.c;
                if (pmbVar != null) {
                    pmbVar.firstFrameRendered = false;
                    k40Var.a = false;
                    pmbVar.setOnReadyListener(new rd8(runnable, currentTimeMillis, (byte) 1));
                    ((hmb) ff8Var.r1).g(false);
                    hb9 hb9Var = ff8Var.a0;
                    if (hb9Var != null) {
                        hb9Var.setAnimation(df8Var.u);
                    }
                    if (ff8Var.s2 > 0 && l.longValue() > ff8Var.s2 - 1400) {
                        l = 0L;
                    }
                    ff8Var.I0(l.longValue(), true);
                    ff8Var.u3 = false;
                    bm.g3(runnable, 400L);
                    if (bool.booleanValue()) {
                        ff8Var.W0(false);
                        break;
                    }
                } else {
                    ((hmb) ff8Var.r1).g(false);
                    ff8Var.setActive(true);
                    ff8Var.u3 = false;
                    ff8Var.J0 = new uv2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        ff8Var.W0(false);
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
                ff8 ff8Var2 = af8Var.x;
                k40 k40Var2 = ff8Var2.n2;
                pmb pmbVar2 = (pmb) k40Var2.c;
                if (pmbVar2 != null) {
                    pmbVar2.firstFrameRendered = false;
                    k40Var2.a = false;
                    pmbVar2.setOnReadyListener(new rd8(runnable2, currentTimeMillis2, (byte) 2));
                    ((hmb) ff8Var2.r1).g(false);
                    hb9 hb9Var2 = ff8Var2.a0;
                    if (hb9Var2 != null) {
                        hb9Var2.setAnimation(df8Var.u);
                    }
                    if (ff8Var2.s2 > 0 && l2.longValue() > ff8Var2.s2 - 1400) {
                        l2 = 0L;
                    }
                    ff8Var2.I0(l2.longValue(), true);
                    ff8Var2.u3 = false;
                    bm.g3(runnable2, 400L);
                    if (bool2.booleanValue()) {
                        ff8Var2.W0(false);
                        break;
                    }
                } else {
                    ((hmb) ff8Var2.r1).g(false);
                    ff8Var2.setActive(true);
                    ff8Var2.u3 = false;
                    ff8Var2.J0 = new uv2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        ff8Var2.W0(false);
                    }
                    bm.g3(runnable2, 400L);
                    break;
                }
                break;
        }
    }
}
