// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class feb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    public /* synthetic */ feb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.j1.f();
                break;
            case 1:
                sebVar.j1.f();
                break;
            case 2:
                sebVar.dismiss();
                sy6.d0(sebVar.a).i2(sebVar.getContext(), sebVar.I1, 1, sebVar.B1, false, false);
                break;
            case 3:
                oj7.s1(sebVar.a).I3("stickers", sebVar.B1, 1, null);
                break;
            default:
                sebVar.dismiss();
                sy6.d0(sebVar.a).i2(sebVar.getContext(), sebVar.I1, 1, sebVar.B1, false, false);
                break;
        }
    }
}
