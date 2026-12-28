// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class jh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ ae3 d;

    public /* synthetic */ jh3(lh3 lh3Var, Runnable runnable, ae3 ae3Var, byte b) {
        this.a = b;
        this.b = lh3Var;
        this.c = runnable;
        this.d = ae3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final ae3 ae3Var = this.d;
        final Runnable runnable = this.c;
        lh3 lh3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                lh3Var.a.execute(new Runnable() { // from class: hh3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ae3 ae3Var2 = ae3Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nh3) ae3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nh3) ae3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                nh3 nh3Var = (nh3) ae3Var2.b;
                                try {
                                    runnable2.run();
                                    nh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                lh3Var.a.execute(new Runnable() { // from class: hh3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ae3 ae3Var2 = ae3Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nh3) ae3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nh3) ae3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                nh3 nh3Var = (nh3) ae3Var2.b;
                                try {
                                    runnable2.run();
                                    nh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                lh3Var.a.execute(new Runnable() { // from class: hh3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        ae3 ae3Var2 = ae3Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nh3) ae3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nh3) ae3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                nh3 nh3Var = (nh3) ae3Var2.b;
                                try {
                                    runnable2.run();
                                    nh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
