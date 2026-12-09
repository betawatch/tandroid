// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ b56 d;

    public /* synthetic */ ah6(kh6 kh6Var, String str, b56 b56Var, byte b) {
        this.a = b;
        this.b = kh6Var;
        this.c = str;
        this.d = b56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        b56 b56Var = this.d;
        String str = this.c;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ah6(kh6Var, str, b56Var, b2));
                break;
            default:
                xi7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                b56Var.run();
                kh6Var.Q = false;
                break;
        }
    }
}
