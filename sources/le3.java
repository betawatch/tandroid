// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class le3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ pdd d;

    public /* synthetic */ le3(ne3 ne3Var, Runnable runnable, pdd pddVar, byte b) {
        this.a = b;
        this.b = ne3Var;
        this.c = runnable;
        this.d = pddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final pdd pddVar = this.d;
        final Runnable runnable = this.c;
        ne3 ne3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ne3Var.a.execute(new Runnable() { // from class: je3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        pdd pddVar2 = pddVar;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pe3) pddVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pe3) pddVar2.b).l(e2);
                                    return;
                                }
                            default:
                                pe3 pe3Var = (pe3) pddVar2.b;
                                try {
                                    runnable2.run();
                                    pe3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pe3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                ne3Var.a.execute(new Runnable() { // from class: je3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        pdd pddVar2 = pddVar;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pe3) pddVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pe3) pddVar2.b).l(e2);
                                    return;
                                }
                            default:
                                pe3 pe3Var = (pe3) pddVar2.b;
                                try {
                                    runnable2.run();
                                    pe3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pe3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                ne3Var.a.execute(new Runnable() { // from class: je3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        pdd pddVar2 = pddVar;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pe3) pddVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pe3) pddVar2.b).l(e2);
                                    return;
                                }
                            default:
                                pe3 pe3Var = (pe3) pddVar2.b;
                                try {
                                    runnable2.run();
                                    pe3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pe3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
