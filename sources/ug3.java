// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ug3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ ui9 d;

    public /* synthetic */ ug3(wg3 wg3Var, Runnable runnable, ui9 ui9Var, byte b) {
        this.a = b;
        this.b = wg3Var;
        this.c = runnable;
        this.d = ui9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final ui9 ui9Var = this.d;
        final Runnable runnable = this.c;
        wg3 wg3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                wg3Var.a.execute(new Runnable() { // from class: sg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ui9 ui9Var2 = ui9Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((yg3) ui9Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((yg3) ui9Var2.a).l(e2);
                                    return;
                                }
                            default:
                                yg3 yg3Var = (yg3) ui9Var2.a;
                                try {
                                    runnable2.run();
                                    yg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    yg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                wg3Var.a.execute(new Runnable() { // from class: sg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ui9 ui9Var2 = ui9Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((yg3) ui9Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((yg3) ui9Var2.a).l(e2);
                                    return;
                                }
                            default:
                                yg3 yg3Var = (yg3) ui9Var2.a;
                                try {
                                    runnable2.run();
                                    yg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    yg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                wg3Var.a.execute(new Runnable() { // from class: sg3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        ui9 ui9Var2 = ui9Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((yg3) ui9Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((yg3) ui9Var2.a).l(e2);
                                    return;
                                }
                            default:
                                yg3 yg3Var = (yg3) ui9Var2.a;
                                try {
                                    runnable2.run();
                                    yg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    yg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
