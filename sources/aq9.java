// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ aq9(kr9 kr9Var, int i, byte b) {
        this.a = b;
        this.b = kr9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                kr9Var.l4(i);
                break;
            case 1:
                kr9Var.k4(i);
                break;
            case 2:
                kr9Var.m4(i);
                break;
            default:
                kr9Var.scrollBy(0, i);
                break;
        }
    }
}
