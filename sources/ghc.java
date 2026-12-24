// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ghc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bic b;
    public final /* synthetic */ String c;
    public final /* synthetic */ fc7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ ghc(bic bicVar, String str, fc7 fc7Var, long j, int i, byte b) {
        this.a = b;
        this.b = bicVar;
        this.c = str;
        this.d = fc7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                bic bicVar = this.b;
                fc7 fc7Var = this.d;
                long j = this.e;
                int i = this.f;
                f6f.b(str, new khc(bicVar, fc7Var, j, i), new khc(bicVar, fc7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                fc7 fc7Var2 = this.d;
                fc7Var2.k.originalLanguage = str;
                bic bicVar2 = this.b;
                bicVar2.getMessagesStorage().c2(this.e, fc7Var2.k);
                bicVar2.x.remove(Integer.valueOf(this.f));
                bicVar2.f(fc7Var2);
                break;
        }
    }
}
