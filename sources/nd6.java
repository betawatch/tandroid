// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ o16 d;

    public /* synthetic */ nd6(xd6 xd6Var, String str, o16 o16Var, byte b) {
        this.a = b;
        this.b = xd6Var;
        this.c = str;
        this.d = o16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        o16 o16Var = this.d;
        String str = this.c;
        xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new nd6(xd6Var, str, o16Var, b2));
                break;
            default:
                ef7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                o16Var.run();
                xd6Var.Q = false;
                break;
        }
    }
}
