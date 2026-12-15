// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cka b;

    public /* synthetic */ bka(cka ckaVar, byte b) {
        this.a = b;
        this.b = ckaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        cka ckaVar = this.b;
        switch (b) {
            case 0:
                String str2 = ckaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = hi6.M0(2131751064, null) + "\n" + ckaVar.b.text;
                } else {
                    str = hi6.M0(2131754704, null);
                }
                dk.r0(ckaVar.c, hi6.M0(2131753880, null), str, null);
                break;
            default:
                dk.r0(ckaVar.c, hi6.M0(2131753880, null), hi6.M0(2131751064, null), null);
                break;
        }
    }
}
