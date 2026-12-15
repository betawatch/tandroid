// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;
    public final /* synthetic */ hq5 c;

    public /* synthetic */ a62(i62 i62Var, hq5 hq5Var, byte b) {
        this.a = b;
        this.b = i62Var;
        this.c = hq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hq5 hq5Var = this.c;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((mo2) hq5Var).x();
                } catch (Exception unused) {
                }
                bm.f3(new a62(i62Var, hq5Var, (byte) 1));
                break;
            default:
                i62Var.j0(hq5Var);
                break;
        }
    }
}
