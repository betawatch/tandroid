// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ke3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ wbd d;

    public /* synthetic */ ie3(ke3 ke3Var, Runnable runnable, wbd wbdVar, byte b) {
        this.a = b;
        this.b = ke3Var;
        this.c = runnable;
        this.d = wbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final wbd wbdVar = this.d;
        final Runnable runnable = this.c;
        ke3 ke3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ke3Var.a.execute(new Runnable() { // from class: ge3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        wbd wbdVar2 = wbdVar;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((me3) wbdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((me3) wbdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                me3 me3Var = (me3) wbdVar2.b;
                                try {
                                    runnable2.run();
                                    me3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    me3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                ke3Var.a.execute(new Runnable() { // from class: ge3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        wbd wbdVar2 = wbdVar;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((me3) wbdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((me3) wbdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                me3 me3Var = (me3) wbdVar2.b;
                                try {
                                    runnable2.run();
                                    me3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    me3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                ke3Var.a.execute(new Runnable() { // from class: ge3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        wbd wbdVar2 = wbdVar;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((me3) wbdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((me3) wbdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                me3 me3Var = (me3) wbdVar2.b;
                                try {
                                    runnable2.run();
                                    me3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    me3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
