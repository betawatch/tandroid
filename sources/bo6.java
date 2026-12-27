// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class bo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a56 b;
    public final /* synthetic */ ko6 c;

    public /* synthetic */ bo6(a56 a56Var, ko6 ko6Var, byte b) {
        this.a = b;
        this.b = a56Var;
        this.c = ko6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ko6 ko6Var = this.c;
        a56 a56Var = this.b;
        switch (b) {
            case 0:
                a56Var.run();
                ko6Var.a();
                break;
            default:
                a56Var.run();
                ko6Var.a();
                break;
        }
    }
}
