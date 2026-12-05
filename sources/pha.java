// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qha b;

    public /* synthetic */ pha(qha qhaVar, byte b) {
        this.a = b;
        this.b = qhaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        qha qhaVar = this.b;
        switch (b) {
            case 0:
                String str2 = qhaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ag6.M0(2131751062, null) + "\n" + qhaVar.b.text;
                } else {
                    str = ag6.M0(2131754704, null);
                }
                rj.r0(qhaVar.c, ag6.M0(2131753879, null), str, null);
                break;
            default:
                rj.r0(qhaVar.c, ag6.M0(2131753879, null), ag6.M0(2131751062, null), null);
                break;
        }
    }
}
