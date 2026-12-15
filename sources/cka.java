// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dka b;

    public /* synthetic */ cka(dka dkaVar, byte b) {
        this.a = b;
        this.b = dkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        dka dkaVar = this.b;
        switch (b) {
            case 0:
                String str2 = dkaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ii6.M0(2131751064, null) + "\n" + dkaVar.b.text;
                } else {
                    str = ii6.M0(2131754704, null);
                }
                dk.r0(dkaVar.c, ii6.M0(2131753880, null), str, null);
                break;
            default:
                dk.r0(dkaVar.c, ii6.M0(2131753880, null), ii6.M0(2131751064, null), null);
                break;
        }
    }
}
