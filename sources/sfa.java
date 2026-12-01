// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfa b;

    public /* synthetic */ sfa(tfa tfaVar, byte b) {
        this.a = b;
        this.b = tfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                String str2 = tfaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ve6.M0(2131751062, null) + "\n" + tfaVar.b.text;
                } else {
                    str = ve6.M0(2131754704, null);
                }
                ij.r0(tfaVar.c, ve6.M0(2131753879, null), str, null);
                break;
            default:
                ij.r0(tfaVar.c, ve6.M0(2131753879, null), ve6.M0(2131751062, null), null);
                break;
        }
    }
}
