// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class iga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jga b;

    public /* synthetic */ iga(jga jgaVar, byte b) {
        this.a = b;
        this.b = jgaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        jga jgaVar = this.b;
        switch (b) {
            case 0:
                String str2 = jgaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = pf6.M0(2131751062, null) + "\n" + jgaVar.b.text;
                } else {
                    str = pf6.M0(2131754704, null);
                }
                qj.r0(jgaVar.c, pf6.M0(2131753879, null), str, null);
                break;
            default:
                qj.r0(jgaVar.c, pf6.M0(2131753879, null), pf6.M0(2131751062, null), null);
                break;
        }
    }
}
