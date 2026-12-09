// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a35 b;
    public final /* synthetic */ glc c;

    public /* synthetic */ g25(a35 a35Var, glc glcVar, byte b) {
        this.a = b;
        this.b = a35Var;
        this.c = glcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        glc glcVar = this.c;
        a35 a35Var = this.b;
        switch (b) {
            case 0:
                if (glcVar != null) {
                    glcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                break;
            case 1:
                if (glcVar != null) {
                    glcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                break;
            default:
                if (glcVar != null) {
                    glcVar.a(Boolean.FALSE);
                }
                a35Var.dismiss();
                break;
        }
    }
}
