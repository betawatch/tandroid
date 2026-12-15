// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jfc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ bb7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ pec(jfc jfcVar, String str, bb7 bb7Var, long j, int i, byte b) {
        this.a = b;
        this.b = jfcVar;
        this.c = str;
        this.d = bb7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                jfc jfcVar = this.b;
                bb7 bb7Var = this.d;
                long j = this.e;
                int i = this.f;
                c3f.b(str, new tec(jfcVar, bb7Var, j, i), new tec(jfcVar, bb7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                bb7 bb7Var2 = this.d;
                bb7Var2.k.originalLanguage = str;
                jfc jfcVar2 = this.b;
                jfcVar2.getMessagesStorage().c2(this.e, bb7Var2.k);
                jfcVar2.x.remove(Integer.valueOf(this.f));
                jfcVar2.f(bb7Var2);
                break;
        }
    }
}
