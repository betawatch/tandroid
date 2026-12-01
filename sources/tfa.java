// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ufa b;

    public /* synthetic */ tfa(ufa ufaVar, byte b) {
        this.a = b;
        this.b = ufaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        ufa ufaVar = this.b;
        switch (b) {
            case 0:
                String str2 = ufaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ue6.M0(2131751062, null) + "\n" + ufaVar.b.text;
                } else {
                    str = ue6.M0(2131754704, null);
                }
                ij.r0(ufaVar.c, ue6.M0(2131753879, null), str, null);
                break;
            default:
                ij.r0(ufaVar.c, ue6.M0(2131753879, null), ue6.M0(2131751062, null), null);
                break;
        }
    }
}
