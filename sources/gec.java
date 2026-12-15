// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class gec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ afc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ xa7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ gec(afc afcVar, String str, xa7 xa7Var, long j, int i, byte b) {
        this.a = b;
        this.b = afcVar;
        this.c = str;
        this.d = xa7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                afc afcVar = this.b;
                xa7 xa7Var = this.d;
                long j = this.e;
                int i = this.f;
                q2f.b(str, new kec(afcVar, xa7Var, j, i), new kec(afcVar, xa7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                xa7 xa7Var2 = this.d;
                xa7Var2.k.originalLanguage = str;
                afc afcVar2 = this.b;
                afcVar2.getMessagesStorage().b2(this.e, xa7Var2.k);
                afcVar2.x.remove(Integer.valueOf(this.f));
                afcVar2.f(xa7Var2);
                break;
        }
    }
}
