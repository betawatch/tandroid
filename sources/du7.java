// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hu7 b;

    public /* synthetic */ du7(hu7 hu7Var, byte b) {
        this.a = b;
        this.b = hu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hu7 hu7Var = this.b;
        switch (b) {
            case 0:
                if (hu7Var.k2) {
                    hu7Var.k2 = false;
                    hu7Var.c2.setLoading(false);
                    hu7Var.b1();
                    break;
                }
                break;
            case 1:
                if (!hu7Var.i2) {
                    hu7Var.i2 = true;
                    hu7Var.h2 = false;
                    hu7Var.g2 = false;
                    hu7Var.dismiss();
                    Runnable runnable = hu7Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!hu7Var.j2) {
                    hu7Var.j2 = true;
                    i75 i75Var = hu7Var.s2;
                    if (i75Var != null) {
                        i75Var.run();
                        break;
                    }
                }
                break;
            case 2:
                hu7Var.a1();
                break;
            default:
                hu7Var.dismiss();
                break;
        }
    }
}
