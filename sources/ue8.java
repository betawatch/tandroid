// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue8 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf8 b;
    public final /* synthetic */ ff8 c;

    public /* synthetic */ ue8(cf8 cf8Var, ff8 ff8Var, byte b) {
        this.a = b;
        this.b = cf8Var;
        this.c = ff8Var;
    }

    @Override // zmc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ff8 ff8Var = this.c;
        cf8 cf8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                long currentTimeMillis = System.currentTimeMillis();
                hf8 hf8Var = cf8Var.x;
                k40 k40Var = hf8Var.n2;
                rmb rmbVar = (rmb) k40Var.c;
                if (rmbVar != null) {
                    rmbVar.firstFrameRendered = false;
                    k40Var.a = false;
                    rmbVar.setOnReadyListener(new td8(runnable, currentTimeMillis, (byte) 1));
                    ((jmb) hf8Var.r1).g(false);
                    jb9 jb9Var = hf8Var.a0;
                    if (jb9Var != null) {
                        jb9Var.setAnimation(ff8Var.u);
                    }
                    if (hf8Var.s2 > 0 && l.longValue() > hf8Var.s2 - 1400) {
                        l = 0L;
                    }
                    hf8Var.I0(l.longValue(), true);
                    hf8Var.u3 = false;
                    bm.g3(runnable, 400L);
                    if (bool.booleanValue()) {
                        hf8Var.W0(false);
                        break;
                    }
                } else {
                    ((jmb) hf8Var.r1).g(false);
                    hf8Var.setActive(true);
                    hf8Var.u3 = false;
                    hf8Var.J0 = new uv2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        hf8Var.W0(false);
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
                hf8 hf8Var2 = cf8Var.x;
                k40 k40Var2 = hf8Var2.n2;
                rmb rmbVar2 = (rmb) k40Var2.c;
                if (rmbVar2 != null) {
                    rmbVar2.firstFrameRendered = false;
                    k40Var2.a = false;
                    rmbVar2.setOnReadyListener(new td8(runnable2, currentTimeMillis2, (byte) 2));
                    ((jmb) hf8Var2.r1).g(false);
                    jb9 jb9Var2 = hf8Var2.a0;
                    if (jb9Var2 != null) {
                        jb9Var2.setAnimation(ff8Var.u);
                    }
                    if (hf8Var2.s2 > 0 && l2.longValue() > hf8Var2.s2 - 1400) {
                        l2 = 0L;
                    }
                    hf8Var2.I0(l2.longValue(), true);
                    hf8Var2.u3 = false;
                    bm.g3(runnable2, 400L);
                    if (bool2.booleanValue()) {
                        hf8Var2.W0(false);
                        break;
                    }
                } else {
                    ((jmb) hf8Var2.r1).g(false);
                    hf8Var2.setActive(true);
                    hf8Var2.u3 = false;
                    hf8Var2.J0 = new uv2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        hf8Var2.W0(false);
                    }
                    bm.g3(runnable2, 400L);
                    break;
                }
                break;
        }
    }
}
