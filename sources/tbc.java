// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class tbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ncc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ e97 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ tbc(ncc nccVar, String str, e97 e97Var, long j, int i, byte b) {
        this.a = b;
        this.b = nccVar;
        this.c = str;
        this.d = e97Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                ncc nccVar = this.b;
                e97 e97Var = this.d;
                long j = this.e;
                int i = this.f;
                a0f.b(str, new xbc(nccVar, e97Var, j, i), new xbc(nccVar, e97Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                e97 e97Var2 = this.d;
                e97Var2.k.originalLanguage = str;
                ncc nccVar2 = this.b;
                nccVar2.getMessagesStorage().a2(this.e, e97Var2.k);
                nccVar2.x.remove(Integer.valueOf(this.f));
                nccVar2.f(e97Var2);
                break;
        }
    }
}
