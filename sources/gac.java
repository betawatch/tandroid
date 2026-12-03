// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class gac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zac b;
    public final /* synthetic */ String c;
    public final /* synthetic */ u87 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ gac(zac zacVar, String str, u87 u87Var, long j, int i, byte b) {
        this.a = b;
        this.b = zacVar;
        this.c = str;
        this.d = u87Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                zac zacVar = this.b;
                u87 u87Var = this.d;
                long j = this.e;
                int i = this.f;
                jye.b(str, new kac(zacVar, u87Var, j, i), new kac(zacVar, u87Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                u87 u87Var2 = this.d;
                u87Var2.k.originalLanguage = str;
                zac zacVar2 = this.b;
                zacVar2.getMessagesStorage().a2(this.e, u87Var2.k);
                zacVar2.w.remove(Integer.valueOf(this.f));
                zacVar2.e(u87Var2);
                break;
        }
    }
}
