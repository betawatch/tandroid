// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class rg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ mnd d;

    public /* synthetic */ rg3(tg3 tg3Var, Runnable runnable, mnd mndVar, byte b) {
        this.a = b;
        this.b = tg3Var;
        this.c = runnable;
        this.d = mndVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final mnd mndVar = this.d;
        final Runnable runnable = this.c;
        tg3 tg3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                tg3Var.a.execute(new Runnable() { // from class: pg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        mnd mndVar2 = mndVar;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((vg3) mndVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((vg3) mndVar2.b).l(e2);
                                    return;
                                }
                            default:
                                vg3 vg3Var = (vg3) mndVar2.b;
                                try {
                                    runnable2.run();
                                    vg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    vg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                tg3Var.a.execute(new Runnable() { // from class: pg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        mnd mndVar2 = mndVar;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((vg3) mndVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((vg3) mndVar2.b).l(e2);
                                    return;
                                }
                            default:
                                vg3 vg3Var = (vg3) mndVar2.b;
                                try {
                                    runnable2.run();
                                    vg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    vg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                tg3Var.a.execute(new Runnable() { // from class: pg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        mnd mndVar2 = mndVar;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((vg3) mndVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((vg3) mndVar2.b).l(e2);
                                    return;
                                }
                            default:
                                vg3 vg3Var = (vg3) mndVar2.b;
                                try {
                                    runnable2.run();
                                    vg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    vg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
