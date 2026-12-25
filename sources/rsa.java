// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rsa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ssa b;

    public /* synthetic */ rsa(ssa ssaVar, byte b) {
        this.a = b;
        this.b = ssaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        ssa ssaVar = this.b;
        switch (b) {
            case 0:
                String str2 = ssaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = uo6.M0(2131751028, null) + "\n" + ssaVar.b.text;
                } else {
                    str = uo6.M0(2131754704, null);
                }
                el.r0(ssaVar.c, uo6.M0(2131753848, null), str, null);
                break;
            default:
                el.r0(ssaVar.c, uo6.M0(2131753848, null), uo6.M0(2131751028, null), null);
                break;
        }
    }
}
