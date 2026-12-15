// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v47 b;

    public /* synthetic */ f47(v47 v47Var, byte b) {
        this.a = b;
        this.b = v47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                v47Var.m0(new f47(v47Var, (byte) 1));
                break;
            default:
                v47Var.p0();
                break;
        }
    }
}
