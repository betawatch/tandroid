// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e10 b;

    public /* synthetic */ dia(e10 e10Var, byte b) {
        this.a = b;
        this.b = e10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e10 e10Var = this.b;
        switch (b) {
            case 0:
                an.J3(((hha) e10Var.j2).h);
                break;
            default:
                e10Var.requestFocus();
                break;
        }
    }
}
