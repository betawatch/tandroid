// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class rec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ db7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ rec(lfc lfcVar, String str, db7 db7Var, long j, int i, byte b) {
        this.a = b;
        this.b = lfcVar;
        this.c = str;
        this.d = db7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                lfc lfcVar = this.b;
                db7 db7Var = this.d;
                long j = this.e;
                int i = this.f;
                e3f.b(str, new vec(lfcVar, db7Var, j, i), new vec(lfcVar, db7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                db7 db7Var2 = this.d;
                db7Var2.k.originalLanguage = str;
                lfc lfcVar2 = this.b;
                lfcVar2.getMessagesStorage().c2(this.e, db7Var2.k);
                lfcVar2.x.remove(Integer.valueOf(this.f));
                lfcVar2.f(db7Var2);
                break;
        }
    }
}
