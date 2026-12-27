// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x85 b;
    public final /* synthetic */ qhe c;

    public /* synthetic */ d85(x85 x85Var, qhe qheVar, byte b) {
        this.a = b;
        this.b = x85Var;
        this.c = qheVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qhe qheVar = this.c;
        x85 x85Var = this.b;
        switch (b) {
            case 0:
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                }
                x85Var.dismiss();
                break;
            case 1:
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                }
                x85Var.dismiss();
                break;
            default:
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                }
                x85Var.dismiss();
                break;
        }
    }
}
