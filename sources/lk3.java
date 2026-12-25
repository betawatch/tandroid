// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class lk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ bw6 d;

    public /* synthetic */ lk3(nk3 nk3Var, Runnable runnable, bw6 bw6Var, byte b) {
        this.a = b;
        this.b = nk3Var;
        this.c = runnable;
        this.d = bw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final bw6 bw6Var = this.d;
        final Runnable runnable = this.c;
        nk3 nk3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nk3Var.a.execute(new Runnable() { // from class: jk3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        bw6 bw6Var2 = bw6Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pk3) bw6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pk3) bw6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                pk3 pk3Var = (pk3) bw6Var2.a;
                                try {
                                    runnable2.run();
                                    pk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                nk3Var.a.execute(new Runnable() { // from class: jk3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        bw6 bw6Var2 = bw6Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pk3) bw6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pk3) bw6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                pk3 pk3Var = (pk3) bw6Var2.a;
                                try {
                                    runnable2.run();
                                    pk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                nk3Var.a.execute(new Runnable() { // from class: jk3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        bw6 bw6Var2 = bw6Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pk3) bw6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pk3) bw6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                pk3 pk3Var = (pk3) bw6Var2.a;
                                try {
                                    runnable2.run();
                                    pk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
