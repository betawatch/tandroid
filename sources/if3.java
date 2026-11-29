// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class if3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ jcd d;

    public /* synthetic */ if3(kf3 kf3Var, Runnable runnable, jcd jcdVar, byte b) {
        this.a = b;
        this.b = kf3Var;
        this.c = runnable;
        this.d = jcdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final jcd jcdVar = this.d;
        final Runnable runnable = this.c;
        kf3 kf3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                kf3Var.a.execute(new Runnable() { // from class: gf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        jcd jcdVar2 = jcdVar;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mf3) jcdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mf3) jcdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                mf3 mf3Var = (mf3) jcdVar2.b;
                                try {
                                    runnable2.run();
                                    mf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                kf3Var.a.execute(new Runnable() { // from class: gf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        jcd jcdVar2 = jcdVar;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mf3) jcdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mf3) jcdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                mf3 mf3Var = (mf3) jcdVar2.b;
                                try {
                                    runnable2.run();
                                    mf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                kf3Var.a.execute(new Runnable() { // from class: gf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        jcd jcdVar2 = jcdVar;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mf3) jcdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mf3) jcdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                mf3 mf3Var = (mf3) jcdVar2.b;
                                try {
                                    runnable2.run();
                                    mf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
