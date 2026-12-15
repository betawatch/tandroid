// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;
    public final /* synthetic */ hb9 c;

    public /* synthetic */ rb9(sp0 sp0Var, hb9 hb9Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = hb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hb9 hb9Var = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new rb9(sp0Var, hb9Var, (byte) 1));
                break;
            default:
                sp0Var.removeView(hb9Var);
                break;
        }
    }
}
