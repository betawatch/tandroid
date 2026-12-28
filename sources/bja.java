// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cja b;

    public /* synthetic */ bja(cja cjaVar, byte b) {
        this.a = b;
        this.b = cjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        cja cjaVar = this.b;
        switch (b) {
            case 0:
                String str2 = cjaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ki6.M0(2131751028, null) + "\n" + cjaVar.b.text;
                } else {
                    str = ki6.M0(2131754704, null);
                }
                qk.r0(cjaVar.c, ki6.M0(2131753848, null), str, null);
                break;
            default:
                qk.r0(cjaVar.c, ki6.M0(2131753848, null), ki6.M0(2131751028, null), null);
                break;
        }
    }
}
