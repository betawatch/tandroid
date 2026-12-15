// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z73 b;

    public /* synthetic */ t73(z73 z73Var, byte b) {
        this.a = b;
        this.b = z73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z73 z73Var = this.b;
        switch (b) {
            case 0:
                z73Var.a.invalidate();
                break;
            default:
                j7a j7aVar = z73Var.c;
                if (j7aVar.getParent() != null) {
                    if (z73Var.d) {
                        bm.E2(j7aVar);
                    } else {
                        try {
                            z73Var.b.removeView(j7aVar);
                        } catch (Exception unused) {
                        }
                    }
                    f49 f49Var = z73Var.q;
                    if (f49Var != null) {
                        f49Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
