// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class asa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bsa b;

    public /* synthetic */ asa(bsa bsaVar, byte b) {
        this.a = b;
        this.b = bsaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
            case 0:
                String str2 = bsaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = on6.M0(2131751064, null) + "\n" + bsaVar.b.text;
                } else {
                    str = on6.M0(2131754704, null);
                }
                ek.r0(bsaVar.c, on6.M0(2131753880, null), str, null);
                break;
            default:
                ek.r0(bsaVar.c, on6.M0(2131753880, null), on6.M0(2131751064, null), null);
                break;
        }
    }
}
