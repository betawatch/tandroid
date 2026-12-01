// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class n9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gac b;
    public final /* synthetic */ String c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ n9c(gac gacVar, String str, z77 z77Var, long j, int i, byte b) {
        this.a = b;
        this.b = gacVar;
        this.c = str;
        this.d = z77Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                gac gacVar = this.b;
                z77 z77Var = this.d;
                long j = this.e;
                int i = this.f;
                mxe.b(str, new r9c(gacVar, z77Var, j, i), new r9c(gacVar, z77Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                z77 z77Var2 = this.d;
                z77Var2.k.originalLanguage = str;
                gac gacVar2 = this.b;
                gacVar2.getMessagesStorage().Z1(this.e, z77Var2.k);
                gacVar2.w.remove(Integer.valueOf(this.f));
                gacVar2.e(z77Var2);
                break;
        }
    }
}
