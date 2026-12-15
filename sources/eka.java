// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fka b;

    public /* synthetic */ eka(fka fkaVar, byte b) {
        this.a = b;
        this.b = fkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        fka fkaVar = this.b;
        switch (b) {
            case 0:
                String str2 = fkaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ki6.M0(2131751064, null) + "\n" + fkaVar.b.text;
                } else {
                    str = ki6.M0(2131754704, null);
                }
                dk.r0(fkaVar.c, ki6.M0(2131753880, null), str, null);
                break;
            default:
                dk.r0(fkaVar.c, ki6.M0(2131753880, null), ki6.M0(2131751064, null), null);
                break;
        }
    }
}
