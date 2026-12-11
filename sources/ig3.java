// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ig3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ a55 d;

    public /* synthetic */ ig3(kg3 kg3Var, Runnable runnable, a55 a55Var, byte b) {
        this.a = b;
        this.b = kg3Var;
        this.c = runnable;
        this.d = a55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final a55 a55Var = this.d;
        final Runnable runnable = this.c;
        kg3 kg3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                kg3Var.a.execute(new Runnable() { // from class: gg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        a55 a55Var2 = a55Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mg3) a55Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mg3) a55Var2.a).l(e2);
                                    return;
                                }
                            default:
                                mg3 mg3Var = (mg3) a55Var2.a;
                                try {
                                    runnable2.run();
                                    mg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                kg3Var.a.execute(new Runnable() { // from class: gg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        a55 a55Var2 = a55Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mg3) a55Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mg3) a55Var2.a).l(e2);
                                    return;
                                }
                            default:
                                mg3 mg3Var = (mg3) a55Var2.a;
                                try {
                                    runnable2.run();
                                    mg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                kg3Var.a.execute(new Runnable() { // from class: gg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        a55 a55Var2 = a55Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mg3) a55Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mg3) a55Var2.a).l(e2);
                                    return;
                                }
                            default:
                                mg3 mg3Var = (mg3) a55Var2.a;
                                try {
                                    runnable2.run();
                                    mg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
