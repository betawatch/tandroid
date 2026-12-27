// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bl5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl5 b;

    public /* synthetic */ bl5(cl5 cl5Var, byte b) {
        this.a = b;
        this.b = cl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cl5 cl5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = cl5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                an.i3(new bl5(cl5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = cl5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                cl5Var.b();
                break;
        }
    }
}
