// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class k9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dac b;
    public final /* synthetic */ String c;
    public final /* synthetic */ a87 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ k9c(dac dacVar, String str, a87 a87Var, long j, int i, byte b) {
        this.a = b;
        this.b = dacVar;
        this.c = str;
        this.d = a87Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                dac dacVar = this.b;
                a87 a87Var = this.d;
                long j = this.e;
                int i = this.f;
                lxe.b(str, new o9c(dacVar, a87Var, j, i), new o9c(dacVar, a87Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                a87 a87Var2 = this.d;
                a87Var2.k.originalLanguage = str;
                dac dacVar2 = this.b;
                dacVar2.getMessagesStorage().Z1(this.e, a87Var2.k);
                dacVar2.w.remove(Integer.valueOf(this.f));
                dacVar2.e(a87Var2);
                break;
        }
    }
}
