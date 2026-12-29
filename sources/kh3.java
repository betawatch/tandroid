// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ be3 d;

    public /* synthetic */ kh3(mh3 mh3Var, Runnable runnable, be3 be3Var, byte b) {
        this.a = b;
        this.b = mh3Var;
        this.c = runnable;
        this.d = be3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final be3 be3Var = this.d;
        final Runnable runnable = this.c;
        mh3 mh3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                mh3Var.a.execute(new Runnable() { // from class: ih3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        be3 be3Var2 = be3Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((oh3) be3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((oh3) be3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                oh3 oh3Var = (oh3) be3Var2.b;
                                try {
                                    runnable2.run();
                                    oh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    oh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                mh3Var.a.execute(new Runnable() { // from class: ih3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        be3 be3Var2 = be3Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((oh3) be3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((oh3) be3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                oh3 oh3Var = (oh3) be3Var2.b;
                                try {
                                    runnable2.run();
                                    oh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    oh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                mh3Var.a.execute(new Runnable() { // from class: ih3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        be3 be3Var2 = be3Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((oh3) be3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((oh3) be3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                oh3 oh3Var = (oh3) be3Var2.b;
                                try {
                                    runnable2.run();
                                    oh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    oh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
