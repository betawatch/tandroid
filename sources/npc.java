// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class npc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hqc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ fi7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ npc(hqc hqcVar, String str, fi7 fi7Var, long j, int i, byte b) {
        this.a = b;
        this.b = hqcVar;
        this.c = str;
        this.d = fi7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                hqc hqcVar = this.b;
                fi7 fi7Var = this.d;
                long j = this.e;
                int i = this.f;
                ggf.b(str, new rpc(hqcVar, fi7Var, j, i), new rpc(hqcVar, fi7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                fi7 fi7Var2 = this.d;
                fi7Var2.k.originalLanguage = str;
                hqc hqcVar2 = this.b;
                hqcVar2.getMessagesStorage().c2(this.e, fi7Var2.k);
                hqcVar2.x.remove(Integer.valueOf(this.f));
                hqcVar2.f(fi7Var2);
                break;
        }
    }
}
