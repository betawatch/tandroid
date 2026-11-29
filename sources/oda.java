// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pda b;

    public /* synthetic */ oda(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                String str2 = pdaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = nd6.M0(2131751038, null) + "\n" + pdaVar.b.text;
                } else {
                    str = nd6.M0(2131754704, null);
                }
                jk.r0(pdaVar.c, nd6.M0(2131753855, null), str, null);
                break;
            default:
                jk.r0(pdaVar.c, nd6.M0(2131753855, null), nd6.M0(2131751038, null), null);
                break;
        }
    }
}
