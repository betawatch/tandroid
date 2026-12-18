// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cr3(gr3 gr3Var, int i, byte b) {
        this.a = b;
        this.b = gr3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                gr3 gr3Var = this.b;
                gr3Var.postOnAnimation(new cr3(gr3Var, this.c, b));
                break;
            default:
                gr3 gr3Var2 = this.b;
                int i = this.c;
                if (gr3Var2.e && !gr3Var2.r && i == gr3Var2.I) {
                    gr3Var2.y = true;
                    gr3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
