// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iga b;

    public /* synthetic */ hga(iga igaVar, byte b) {
        this.a = b;
        this.b = igaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        iga igaVar = this.b;
        switch (b) {
            case 0:
                String str2 = igaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = of6.M0(2131751062, null) + "\n" + igaVar.b.text;
                } else {
                    str = of6.M0(2131754704, null);
                }
                qj.r0(igaVar.c, of6.M0(2131753879, null), str, null);
                break;
            default:
                qj.r0(igaVar.c, of6.M0(2131753879, null), of6.M0(2131751062, null), null);
                break;
        }
    }
}
