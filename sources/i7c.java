// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class i7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b8c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ s67 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ i7c(b8c b8cVar, String str, s67 s67Var, long j, int i, byte b) {
        this.a = b;
        this.b = b8cVar;
        this.c = str;
        this.d = s67Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                b8c b8cVar = this.b;
                s67 s67Var = this.d;
                long j = this.e;
                int i = this.f;
                jue.b(str, new m7c(b8cVar, s67Var, j, i), new m7c(b8cVar, s67Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                s67 s67Var2 = this.d;
                s67Var2.k.originalLanguage = str;
                b8c b8cVar2 = this.b;
                b8cVar2.getMessagesStorage().Z1(this.e, s67Var2.k);
                b8cVar2.w.remove(Integer.valueOf(this.f));
                b8cVar2.e(s67Var2);
                break;
        }
    }
}
