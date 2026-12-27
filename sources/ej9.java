// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dr0 b;
    public final /* synthetic */ ti9 c;

    public /* synthetic */ ej9(dr0 dr0Var, ti9 ti9Var, byte b) {
        this.a = b;
        this.b = dr0Var;
        this.c = ti9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti9 ti9Var = this.c;
        dr0 dr0Var = this.b;
        switch (b) {
            case 0:
                an.h3(new ej9(dr0Var, ti9Var, (byte) 1));
                break;
            default:
                dr0Var.removeView(ti9Var);
                break;
        }
    }
}
