// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class eoc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yoc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ qh7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ eoc(yoc yocVar, String str, qh7 qh7Var, long j, int i, byte b) {
        this.a = b;
        this.b = yocVar;
        this.c = str;
        this.d = qh7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                yoc yocVar = this.b;
                qh7 qh7Var = this.d;
                long j = this.e;
                int i = this.f;
                yef.b(str, new ioc(yocVar, qh7Var, j, i), new ioc(yocVar, qh7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                qh7 qh7Var2 = this.d;
                qh7Var2.k.originalLanguage = str;
                yoc yocVar2 = this.b;
                yocVar2.getMessagesStorage().c2(this.e, qh7Var2.k);
                yocVar2.x.remove(Integer.valueOf(this.f));
                yocVar2.f(qh7Var2);
                break;
        }
    }
}
