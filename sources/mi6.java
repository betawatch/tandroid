// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ l66 d;

    public /* synthetic */ mi6(wi6 wi6Var, String str, l66 l66Var, byte b) {
        this.a = b;
        this.b = wi6Var;
        this.c = str;
        this.d = l66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        l66 l66Var = this.d;
        String str = this.c;
        wi6 wi6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new mi6(wi6Var, str, l66Var, b2));
                break;
            default:
                pk7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                l66Var.run();
                wi6Var.Q = false;
                break;
        }
    }
}
