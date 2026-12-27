// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq3 b;

    public /* synthetic */ mq3(qq3 qq3Var, byte b) {
        this.a = b;
        this.b = qq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qq3 qq3Var = this.b;
        switch (b) {
            case 0:
                qq3Var.X(false);
                break;
            default:
                qq3Var.O(true);
                break;
        }
    }
}
