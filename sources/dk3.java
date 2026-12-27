// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class dk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ gk3 d;

    public /* synthetic */ dk3(fk3 fk3Var, Runnable runnable, gk3 gk3Var, byte b) {
        this.a = b;
        this.b = fk3Var;
        this.c = runnable;
        this.d = gk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final gk3 gk3Var = this.d;
        final Runnable runnable = this.c;
        fk3 fk3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                fk3Var.a.execute(new Runnable() { // from class: bk3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        gk3 gk3Var2 = gk3Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ik3) gk3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ik3) gk3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ik3 ik3Var = (ik3) gk3Var2.b;
                                try {
                                    runnable2.run();
                                    ik3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ik3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                fk3Var.a.execute(new Runnable() { // from class: bk3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        gk3 gk3Var2 = gk3Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ik3) gk3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ik3) gk3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ik3 ik3Var = (ik3) gk3Var2.b;
                                try {
                                    runnable2.run();
                                    ik3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ik3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                fk3Var.a.execute(new Runnable() { // from class: bk3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        gk3 gk3Var2 = gk3Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ik3) gk3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ik3) gk3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ik3 ik3Var = (ik3) gk3Var2.b;
                                try {
                                    runnable2.run();
                                    ik3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ik3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
