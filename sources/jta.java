// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lta b;

    public /* synthetic */ jta(lta ltaVar, byte b) {
        this.a = b;
        this.b = ltaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        lta ltaVar = this.b;
        switch (b) {
            case 0:
                String str2 = ltaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = qo6.M0(2131751028, null) + "\n" + ltaVar.b.text;
                } else {
                    str = qo6.M0(2131754704, null);
                }
                dl.r0(ltaVar.c, qo6.M0(2131753848, null), str, null);
                break;
            default:
                dl.r0(ltaVar.c, qo6.M0(2131753848, null), qo6.M0(2131751028, null), null);
                break;
        }
    }
}
