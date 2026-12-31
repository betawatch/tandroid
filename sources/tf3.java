// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class tf3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ b93 d;

    public /* synthetic */ tf3(vf3 vf3Var, Runnable runnable, b93 b93Var, byte b) {
        this.a = b;
        this.b = vf3Var;
        this.c = runnable;
        this.d = b93Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final b93 b93Var = this.d;
        final Runnable runnable = this.c;
        vf3 vf3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                vf3Var.a.execute(new Runnable() { // from class: rf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        b93 b93Var2 = b93Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((xf3) b93Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((xf3) b93Var2.a).l(e2);
                                    return;
                                }
                            default:
                                xf3 xf3Var = (xf3) b93Var2.a;
                                try {
                                    runnable2.run();
                                    xf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    xf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                vf3Var.a.execute(new Runnable() { // from class: rf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        b93 b93Var2 = b93Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((xf3) b93Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((xf3) b93Var2.a).l(e2);
                                    return;
                                }
                            default:
                                xf3 xf3Var = (xf3) b93Var2.a;
                                try {
                                    runnable2.run();
                                    xf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    xf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                vf3Var.a.execute(new Runnable() { // from class: rf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        b93 b93Var2 = b93Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((xf3) b93Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((xf3) b93Var2.a).l(e2);
                                    return;
                                }
                            default:
                                xf3 xf3Var = (xf3) b93Var2.a;
                                try {
                                    runnable2.run();
                                    xf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    xf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
