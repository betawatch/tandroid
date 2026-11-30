// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pea b;

    public /* synthetic */ oea(pea peaVar, byte b) {
        this.a = b;
        this.b = peaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        pea peaVar = this.b;
        switch (b) {
            case 0:
                String str2 = peaVar.b.text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = xd6.M0(2131751062, null) + "\n" + peaVar.b.text;
                } else {
                    str = xd6.M0(2131754704, null);
                }
                jj.r0(peaVar.c, xd6.M0(2131753879, null), str, null);
                break;
            default:
                jj.r0(peaVar.c, xd6.M0(2131753879, null), xd6.M0(2131751062, null), null);
                break;
        }
    }
}
