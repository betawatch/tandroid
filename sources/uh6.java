// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class uh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ uh6(fi6 fi6Var, int i, byte b) {
        this.a = b;
        this.b = fi6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fi6 fi6Var = this.b;
        switch (b) {
            case 0:
                fi6Var.P = false;
                fi6Var.j(i);
                break;
            case 1:
                fi6Var.P = false;
                fi6Var.j(i);
                break;
            case 2:
                fi6Var.Z0(i, null, true, null);
                break;
            default:
                fi6Var.Z0(i, null, true, null);
                break;
        }
    }
}
