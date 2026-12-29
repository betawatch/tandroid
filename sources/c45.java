// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x45 b;
    public final /* synthetic */ ubf c;

    public /* synthetic */ c45(x45 x45Var, ubf ubfVar, byte b) {
        this.a = b;
        this.b = x45Var;
        this.c = ubfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ubf ubfVar = this.c;
        x45 x45Var = this.b;
        switch (b) {
            case 0:
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                }
                x45Var.dismiss();
                break;
            case 1:
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                }
                x45Var.dismiss();
                break;
            default:
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                }
                x45Var.dismiss();
                break;
        }
    }
}
