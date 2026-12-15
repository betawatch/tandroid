// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw5 b;
    public final /* synthetic */ aa8 c;

    public /* synthetic */ jw5(lw5 lw5Var, aa8 aa8Var, byte b) {
        this.a = b;
        this.b = lw5Var;
        this.c = aa8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aa8 aa8Var = this.c;
        lw5 lw5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new jw5(lw5Var, aa8Var, (byte) 1));
                break;
            default:
                lw5Var.i = aa8Var.a;
                break;
        }
    }
}
