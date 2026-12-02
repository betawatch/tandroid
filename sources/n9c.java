// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
