// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class f7e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7e b;
    public final /* synthetic */ String c;
    public final /* synthetic */ hh7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ f7e(z7e z7eVar, String str, hh7 hh7Var, long j, int i, byte b) {
        this.a = b;
        this.b = z7eVar;
        this.c = str;
        this.d = hh7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                z7e z7eVar = this.b;
                hh7 hh7Var = this.d;
                long j = this.e;
                int i = this.f;
                cyg.b(str, new j7e(z7eVar, hh7Var, j, i), new j7e(z7eVar, hh7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                hh7 hh7Var2 = this.d;
                hh7Var2.k.originalLanguage = str;
                z7e z7eVar2 = this.b;
                z7eVar2.getMessagesStorage().d2(this.e, hh7Var2.k);
                z7eVar2.y.remove(Integer.valueOf(this.f));
                z7eVar2.f(hh7Var2);
                break;
        }
    }
}
