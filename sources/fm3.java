// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fm3(jm3 jm3Var, int i, byte b) {
        this.a = b;
        this.b = jm3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                jm3 jm3Var = this.b;
                jm3Var.postOnAnimation(new fm3(jm3Var, this.c, b));
                break;
            default:
                jm3 jm3Var2 = this.b;
                int i = this.c;
                if (jm3Var2.e && !jm3Var2.r && i == jm3Var2.F) {
                    jm3Var2.y = true;
                    jm3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
