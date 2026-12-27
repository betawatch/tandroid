// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class as3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ as3(es3 es3Var, int i, byte b) {
        this.a = b;
        this.b = es3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                es3 es3Var = this.b;
                es3Var.postOnAnimation(new as3(es3Var, this.c, b));
                break;
            default:
                es3 es3Var2 = this.b;
                int i = this.c;
                if (es3Var2.e && !es3Var2.r && i == es3Var2.I) {
                    es3Var2.y = true;
                    es3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
