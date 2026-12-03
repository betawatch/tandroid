// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class fac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yac b;
    public final /* synthetic */ String c;
    public final /* synthetic */ s87 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ fac(yac yacVar, String str, s87 s87Var, long j, int i, byte b) {
        this.a = b;
        this.b = yacVar;
        this.c = str;
        this.d = s87Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                yac yacVar = this.b;
                s87 s87Var = this.d;
                long j = this.e;
                int i = this.f;
                jye.b(str, new jac(yacVar, s87Var, j, i), new jac(yacVar, s87Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                s87 s87Var2 = this.d;
                s87Var2.k.originalLanguage = str;
                yac yacVar2 = this.b;
                yacVar2.getMessagesStorage().Z1(this.e, s87Var2.k);
                yacVar2.w.remove(Integer.valueOf(this.f));
                yacVar2.e(s87Var2);
                break;
        }
    }
}
