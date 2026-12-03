// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                    str = qf6.M0(2131751062, null) + "\n" + jgaVar.b.text;
                } else {
                    str = qf6.M0(2131754704, null);
                }
                rj.r0(jgaVar.c, qf6.M0(2131753879, null), str, null);
                break;
            default:
                rj.r0(jgaVar.c, qf6.M0(2131753879, null), qf6.M0(2131751062, null), null);
                break;
        }
    }
}
