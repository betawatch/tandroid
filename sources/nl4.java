// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl4 b;
    public final /* synthetic */ hl9 c;

    public /* synthetic */ nl4(sl4 sl4Var, hl9 hl9Var, byte b) {
        this.a = b;
        this.b = sl4Var;
        this.c = hl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hl9 hl9Var = this.c;
        sl4 sl4Var = this.b;
        sl4Var.getClass();
        switch (b) {
            case 0:
                hl.e3(new nl4(sl4Var, hl9Var, (byte) 1), 320L);
                break;
            default:
                hl9Var.a(new lk3(sl4Var, (byte) 9));
                break;
        }
    }
}
