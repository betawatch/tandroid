// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class aia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bia b;

    public /* synthetic */ aia(bia biaVar, byte b) {
        this.a = b;
        this.b = biaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        bia biaVar = this.b;
        switch (b) {
            case 0:
                String str2 = biaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = fg6.M0(2131751063, null) + "\n" + biaVar.b.text;
                } else {
                    str = fg6.M0(2131754704, null);
                }
                xj.r0(biaVar.c, fg6.M0(2131753879, null), str, null);
                break;
            default:
                xj.r0(biaVar.c, fg6.M0(2131753879, null), fg6.M0(2131751063, null), null);
                break;
        }
    }
}
