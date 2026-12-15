// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ hn6(pn6 pn6Var, int i, byte b) {
        this.a = b;
        this.b = pn6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pn6 pn6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new hn6(pn6Var, i, (byte) 1));
                break;
            case 1:
                pn6Var.z(i);
                break;
            default:
                pn6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
