// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ek3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ hk3 d;

    public /* synthetic */ ek3(gk3 gk3Var, Runnable runnable, hk3 hk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
        this.c = runnable;
        this.d = hk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final hk3 hk3Var = this.d;
        final Runnable runnable = this.c;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gk3Var.a.execute(new Runnable() { // from class: ck3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        hk3 hk3Var2 = hk3Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jk3) hk3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jk3) hk3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                jk3 jk3Var = (jk3) hk3Var2.b;
                                try {
                                    runnable2.run();
                                    jk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                gk3Var.a.execute(new Runnable() { // from class: ck3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        hk3 hk3Var2 = hk3Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jk3) hk3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jk3) hk3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                jk3 jk3Var = (jk3) hk3Var2.b;
                                try {
                                    runnable2.run();
                                    jk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                gk3Var.a.execute(new Runnable() { // from class: ck3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        hk3 hk3Var2 = hk3Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jk3) hk3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jk3) hk3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                jk3 jk3Var = (jk3) hk3Var2.b;
                                try {
                                    runnable2.run();
                                    jk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
