// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ kn3(on3 on3Var, int i, byte b) {
        this.a = b;
        this.b = on3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                on3 on3Var = this.b;
                on3Var.postOnAnimation(new kn3(on3Var, this.c, b));
                break;
            default:
                on3 on3Var2 = this.b;
                int i = this.c;
                if (on3Var2.e && !on3Var2.r && i == on3Var2.I) {
                    on3Var2.y = true;
                    on3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
