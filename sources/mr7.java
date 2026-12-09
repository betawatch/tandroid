// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr7 b;

    public /* synthetic */ mr7(sr7 sr7Var, byte b) {
        this.a = b;
        this.b = sr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sr7 sr7Var = this.b;
        switch (b) {
            case 0:
                bm.w1(sr7Var.h1);
                break;
            default:
                bm.H3(sr7Var.i1.getEditText());
                break;
        }
    }
}
