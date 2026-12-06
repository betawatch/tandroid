// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class eg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ bu9 d;

    public /* synthetic */ eg3(gg3 gg3Var, Runnable runnable, bu9 bu9Var, byte b) {
        this.a = b;
        this.b = gg3Var;
        this.c = runnable;
        this.d = bu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final bu9 bu9Var = this.d;
        final Runnable runnable = this.c;
        gg3 gg3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gg3Var.a.execute(new Runnable() { // from class: cg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        bu9 bu9Var2 = bu9Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ig3) bu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ig3) bu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ig3 ig3Var = (ig3) bu9Var2.b;
                                try {
                                    runnable2.run();
                                    ig3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ig3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                gg3Var.a.execute(new Runnable() { // from class: cg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        bu9 bu9Var2 = bu9Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ig3) bu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ig3) bu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ig3 ig3Var = (ig3) bu9Var2.b;
                                try {
                                    runnable2.run();
                                    ig3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ig3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                gg3Var.a.execute(new Runnable() { // from class: cg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        bu9 bu9Var2 = bu9Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ig3) bu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ig3) bu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ig3 ig3Var = (ig3) bu9Var2.b;
                                try {
                                    runnable2.run();
                                    ig3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ig3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
