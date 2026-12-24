// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tta b;

    public /* synthetic */ rta(tta ttaVar, byte b) {
        this.a = b;
        this.b = ttaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        tta ttaVar = this.b;
        switch (b) {
            case 0:
                String str2 = ttaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = xo6.M0(2131751028, null) + "\n" + ttaVar.b.text;
                } else {
                    str = xo6.M0(2131754704, null);
                }
                el.r0(ttaVar.c, xo6.M0(2131753848, null), str, null);
                break;
            default:
                el.r0(ttaVar.c, xo6.M0(2131753848, null), xo6.M0(2131751028, null), null);
                break;
        }
    }
}
