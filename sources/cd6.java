// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ v06 d;

    public /* synthetic */ cd6(md6 md6Var, String str, v06 v06Var, byte b) {
        this.a = b;
        this.b = md6Var;
        this.c = str;
        this.d = v06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        v06 v06Var = this.d;
        String str = this.c;
        md6 md6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new cd6(md6Var, str, v06Var, b2));
                break;
            default:
                rd7.g1().edit().putBoolean("langpack_patched" + str, true).apply();
                v06Var.run();
                md6Var.Q = false;
                break;
        }
    }
}
