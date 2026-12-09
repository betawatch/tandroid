// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ xu9 d;

    public /* synthetic */ jg3(lg3 lg3Var, Runnable runnable, xu9 xu9Var, byte b) {
        this.a = b;
        this.b = lg3Var;
        this.c = runnable;
        this.d = xu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final xu9 xu9Var = this.d;
        final Runnable runnable = this.c;
        lg3 lg3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                lg3Var.a.execute(new Runnable() { // from class: hg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        xu9 xu9Var2 = xu9Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ng3) xu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ng3) xu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ng3 ng3Var = (ng3) xu9Var2.b;
                                try {
                                    runnable2.run();
                                    ng3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ng3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                lg3Var.a.execute(new Runnable() { // from class: hg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        xu9 xu9Var2 = xu9Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ng3) xu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ng3) xu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ng3 ng3Var = (ng3) xu9Var2.b;
                                try {
                                    runnable2.run();
                                    ng3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ng3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                lg3Var.a.execute(new Runnable() { // from class: hg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        xu9 xu9Var2 = xu9Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ng3) xu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ng3) xu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ng3 ng3Var = (ng3) xu9Var2.b;
                                try {
                                    runnable2.run();
                                    ng3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ng3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
