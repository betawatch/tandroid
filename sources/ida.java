// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ida implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jda b;

    public /* synthetic */ ida(jda jdaVar, byte b) {
        this.a = b;
        this.b = jdaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        jda jdaVar = this.b;
        switch (b) {
            case 0:
                String str2 = jdaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = sc6.M0(2131751062, null) + "\n" + jdaVar.b.text;
                } else {
                    str = sc6.M0(2131754704, null);
                }
                ij.r0(jdaVar.c, sc6.M0(2131753879, null), str, null);
                break;
            default:
                ij.r0(jdaVar.c, sc6.M0(2131753879, null), sc6.M0(2131751062, null), null);
                break;
        }
    }
}
