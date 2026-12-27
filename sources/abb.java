// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class abb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;
    public final /* synthetic */ g75 c;

    public /* synthetic */ abb(geb gebVar, g75 g75Var, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = g75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g75 g75Var = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                if (g75Var != null) {
                    g75Var.dismiss();
                    gebVar.P0 = true;
                }
                gebVar.dismiss();
                break;
            default:
                if (g75Var != null) {
                    g75Var.dismiss();
                    gebVar.P0 = true;
                }
                gebVar.dismiss();
                break;
        }
    }
}
