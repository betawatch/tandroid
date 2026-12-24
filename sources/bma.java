// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cma b;

    public /* synthetic */ bma(cma cmaVar, byte b) {
        this.a = b;
        this.b = cmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        cma cmaVar = this.b;
        switch (b) {
            case 0:
                String str2 = cmaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = wi6.M0(2131751061, null) + "\n" + cmaVar.b.text;
                } else {
                    str = wi6.M0(2131754704, null);
                }
                dk.r0(cmaVar.c, wi6.M0(2131753880, null), str, null);
                break;
            default:
                dk.r0(cmaVar.c, wi6.M0(2131753880, null), wi6.M0(2131751061, null), null);
                break;
        }
    }
}
