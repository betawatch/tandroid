// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr9 b;
    public final /* synthetic */ og9 c;

    public /* synthetic */ hq9(kr9 kr9Var, og9 og9Var, byte b) {
        this.a = b;
        this.b = kr9Var;
        this.c = og9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        og9 og9Var = this.c;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                kr9Var.setItemAnimator(og9Var);
                break;
            case 1:
                kr9Var.setItemAnimator(og9Var);
                break;
            default:
                kr9Var.setItemAnimator(og9Var);
                break;
        }
    }
}
