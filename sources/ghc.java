// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class ghc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aic b;
    public final /* synthetic */ String c;
    public final /* synthetic */ fc7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ ghc(aic aicVar, String str, fc7 fc7Var, long j, int i, byte b) {
        this.a = b;
        this.b = aicVar;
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
                aic aicVar = this.b;
                fc7 fc7Var = this.d;
                long j = this.e;
                int i = this.f;
                e6f.b(str, new khc(aicVar, fc7Var, j, i), new khc(aicVar, fc7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                fc7 fc7Var2 = this.d;
                fc7Var2.k.originalLanguage = str;
                aic aicVar2 = this.b;
                aicVar2.getMessagesStorage().c2(this.e, fc7Var2.k);
                aicVar2.x.remove(Integer.valueOf(this.f));
                aicVar2.f(fc7Var2);
                break;
        }
    }
}
