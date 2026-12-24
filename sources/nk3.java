// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class nk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ ew6 d;

    public /* synthetic */ nk3(pk3 pk3Var, Runnable runnable, ew6 ew6Var, byte b) {
        this.a = b;
        this.b = pk3Var;
        this.c = runnable;
        this.d = ew6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final ew6 ew6Var = this.d;
        final Runnable runnable = this.c;
        pk3 pk3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pk3Var.a.execute(new Runnable() { // from class: lk3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ew6 ew6Var2 = ew6Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((rk3) ew6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((rk3) ew6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                rk3 rk3Var = (rk3) ew6Var2.a;
                                try {
                                    runnable2.run();
                                    rk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    rk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                pk3Var.a.execute(new Runnable() { // from class: lk3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ew6 ew6Var2 = ew6Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((rk3) ew6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((rk3) ew6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                rk3 rk3Var = (rk3) ew6Var2.a;
                                try {
                                    runnable2.run();
                                    rk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    rk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                pk3Var.a.execute(new Runnable() { // from class: lk3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        ew6 ew6Var2 = ew6Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((rk3) ew6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((rk3) ew6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                rk3 rk3Var = (rk3) ew6Var2.a;
                                try {
                                    runnable2.run();
                                    rk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    rk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
