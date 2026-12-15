// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hfc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ab7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ nec(hfc hfcVar, String str, ab7 ab7Var, long j, int i, byte b) {
        this.a = b;
        this.b = hfcVar;
        this.c = str;
        this.d = ab7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                hfc hfcVar = this.b;
                ab7 ab7Var = this.d;
                long j = this.e;
                int i = this.f;
                a3f.b(str, new rec(hfcVar, ab7Var, j, i), new rec(hfcVar, ab7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                ab7 ab7Var2 = this.d;
                ab7Var2.k.originalLanguage = str;
                hfc hfcVar2 = this.b;
                hfcVar2.getMessagesStorage().c2(this.e, ab7Var2.k);
                hfcVar2.x.remove(Integer.valueOf(this.f));
                hfcVar2.f(ab7Var2);
                break;
        }
    }
}
