// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class en6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ eb6 d;

    public /* synthetic */ en6(on6 on6Var, String str, eb6 eb6Var, byte b) {
        this.a = b;
        this.b = on6Var;
        this.c = str;
        this.d = eb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        eb6 eb6Var = this.d;
        String str = this.c;
        on6 on6Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new en6(on6Var, str, eb6Var, b2));
                break;
            default:
                ep7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                eb6Var.run();
                on6Var.Q = false;
                break;
        }
    }
}
