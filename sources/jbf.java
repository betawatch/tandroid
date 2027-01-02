// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class jbf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fcf b;
    public final /* synthetic */ String c;
    public final /* synthetic */ n57 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ jbf(fcf fcfVar, String str, n57 n57Var, long j, int i, byte b) {
        this.a = b;
        this.b = fcfVar;
        this.c = str;
        this.d = n57Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                fcf fcfVar = this.b;
                n57 n57Var = this.d;
                long j = this.e;
                int i = this.f;
                q06.b(str, new pbf(fcfVar, n57Var, j, i), new pbf(fcfVar, n57Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                n57 n57Var2 = this.d;
                n57Var2.k.originalLanguage = str;
                fcf fcfVar2 = this.b;
                fcfVar2.getMessagesStorage().e2(this.e, n57Var2.k);
                fcfVar2.y.remove(Integer.valueOf(this.f));
                fcfVar2.h(n57Var2);
                break;
        }
    }
}
