// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class tcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ pa7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ tcc(ndc ndcVar, String str, pa7 pa7Var, long j, int i, byte b) {
        this.a = b;
        this.b = ndcVar;
        this.c = str;
        this.d = pa7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                ndc ndcVar = this.b;
                pa7 pa7Var = this.d;
                long j = this.e;
                int i = this.f;
                z0f.b(str, new xcc(ndcVar, pa7Var, j, i), new xcc(ndcVar, pa7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                pa7 pa7Var2 = this.d;
                pa7Var2.k.originalLanguage = str;
                ndc ndcVar2 = this.b;
                ndcVar2.getMessagesStorage().a2(this.e, pa7Var2.k);
                ndcVar2.x.remove(Integer.valueOf(this.f));
                ndcVar2.f(pa7Var2);
                break;
        }
    }
}
