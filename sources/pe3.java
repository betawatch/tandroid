// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class pe3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ se3 d;

    public /* synthetic */ pe3(re3 re3Var, Runnable runnable, se3 se3Var, byte b) {
        this.a = b;
        this.b = re3Var;
        this.c = runnable;
        this.d = se3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final se3 se3Var = this.d;
        final Runnable runnable = this.c;
        re3 re3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                re3Var.a.execute(new Runnable() { // from class: ne3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        se3 se3Var2 = se3Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ue3) se3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ue3) se3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ue3 ue3Var = (ue3) se3Var2.b;
                                try {
                                    runnable2.run();
                                    ue3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ue3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                re3Var.a.execute(new Runnable() { // from class: ne3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        se3 se3Var2 = se3Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ue3) se3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ue3) se3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ue3 ue3Var = (ue3) se3Var2.b;
                                try {
                                    runnable2.run();
                                    ue3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ue3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                re3Var.a.execute(new Runnable() { // from class: ne3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        se3 se3Var2 = se3Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ue3) se3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ue3) se3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ue3 ue3Var = (ue3) se3Var2.b;
                                try {
                                    runnable2.run();
                                    ue3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ue3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
