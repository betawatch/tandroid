// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zac b;
    public final /* synthetic */ String c;
    public final /* synthetic */ t87 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ gac(zac zacVar, String str, t87 t87Var, long j, int i, byte b) {
        this.a = b;
        this.b = zacVar;
        this.c = str;
        this.d = t87Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                zac zacVar = this.b;
                t87 t87Var = this.d;
                long j = this.e;
                int i = this.f;
                kye.b(str, new kac(zacVar, t87Var, j, i), new kac(zacVar, t87Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                t87 t87Var2 = this.d;
                t87Var2.k.originalLanguage = str;
                zac zacVar2 = this.b;
                zacVar2.getMessagesStorage().Z1(this.e, t87Var2.k);
                zacVar2.w.remove(Integer.valueOf(this.f));
                zacVar2.e(t87Var2);
                break;
        }
    }
}
