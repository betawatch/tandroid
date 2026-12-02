// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class ff3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ l25 d;

    public /* synthetic */ ff3(hf3 hf3Var, Runnable runnable, l25 l25Var, byte b) {
        this.a = b;
        this.b = hf3Var;
        this.c = runnable;
        this.d = l25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final l25 l25Var = this.d;
        final Runnable runnable = this.c;
        hf3 hf3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hf3Var.a.execute(new Runnable() { // from class: df3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        l25 l25Var2 = l25Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jf3) l25Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jf3) l25Var2.a).l(e2);
                                    return;
                                }
                            default:
                                jf3 jf3Var = (jf3) l25Var2.a;
                                try {
                                    runnable2.run();
                                    jf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                hf3Var.a.execute(new Runnable() { // from class: df3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        l25 l25Var2 = l25Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jf3) l25Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jf3) l25Var2.a).l(e2);
                                    return;
                                }
                            default:
                                jf3 jf3Var = (jf3) l25Var2.a;
                                try {
                                    runnable2.run();
                                    jf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                hf3Var.a.execute(new Runnable() { // from class: df3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        l25 l25Var2 = l25Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jf3) l25Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jf3) l25Var2.a).l(e2);
                                    return;
                                }
                            default:
                                jf3 jf3Var = (jf3) l25Var2.a;
                                try {
                                    runnable2.run();
                                    jf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
