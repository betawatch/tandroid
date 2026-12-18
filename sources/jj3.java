// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ uu6 d;

    public /* synthetic */ jj3(lj3 lj3Var, Runnable runnable, uu6 uu6Var, byte b) {
        this.a = b;
        this.b = lj3Var;
        this.c = runnable;
        this.d = uu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final uu6 uu6Var = this.d;
        final Runnable runnable = this.c;
        lj3 lj3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                lj3Var.a.execute(new Runnable() { // from class: hj3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        uu6 uu6Var2 = uu6Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nj3) uu6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nj3) uu6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                nj3 nj3Var = (nj3) uu6Var2.a;
                                try {
                                    runnable2.run();
                                    nj3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nj3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                lj3Var.a.execute(new Runnable() { // from class: hj3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        uu6 uu6Var2 = uu6Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nj3) uu6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nj3) uu6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                nj3 nj3Var = (nj3) uu6Var2.a;
                                try {
                                    runnable2.run();
                                    nj3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nj3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                lj3Var.a.execute(new Runnable() { // from class: hj3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        uu6 uu6Var2 = uu6Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nj3) uu6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nj3) uu6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                nj3 nj3Var = (nj3) uu6Var2.a;
                                try {
                                    runnable2.run();
                                    nj3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nj3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
