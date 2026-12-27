// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ksa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lsa b;

    public /* synthetic */ ksa(lsa lsaVar, byte b) {
        this.a = b;
        this.b = lsaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        lsa lsaVar = this.b;
        switch (b) {
            case 0:
                String str2 = lsaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = oo6.M0(2131751028, null) + "\n" + lsaVar.b.text;
                } else {
                    str = oo6.M0(2131754704, null);
                }
                dl.r0(lsaVar.c, oo6.M0(2131753848, null), str, null);
                break;
            default:
                dl.r0(lsaVar.c, oo6.M0(2131753848, null), oo6.M0(2131751028, null), null);
                break;
        }
    }
}
