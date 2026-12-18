// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hnc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ug7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ hnc(boc bocVar, String str, ug7 ug7Var, long j, int i, byte b) {
        this.a = b;
        this.b = bocVar;
        this.c = str;
        this.d = ug7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                boc bocVar = this.b;
                ug7 ug7Var = this.d;
                long j = this.e;
                int i = this.f;
                tdf.b(str, new lnc(bocVar, ug7Var, j, i), new lnc(bocVar, ug7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                ug7 ug7Var2 = this.d;
                ug7Var2.k.originalLanguage = str;
                boc bocVar2 = this.b;
                bocVar2.getMessagesStorage().c2(this.e, ug7Var2.k);
                bocVar2.x.remove(Integer.valueOf(this.f));
                bocVar2.f(ug7Var2);
                break;
        }
    }
}
