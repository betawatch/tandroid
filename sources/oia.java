// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;

    public /* synthetic */ oia(pia piaVar, byte b) {
        this.a = b;
        this.b = piaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                String str2 = piaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = jh6.M0(2131751064, null) + "\n" + piaVar.b.text;
                } else {
                    str = jh6.M0(2131754704, null);
                }
                ck.r0(piaVar.c, jh6.M0(2131753880, null), str, null);
                break;
            default:
                ck.r0(piaVar.c, jh6.M0(2131753880, null), jh6.M0(2131751064, null), null);
                break;
        }
    }
}
