// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jfd implements mz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ofd b;

    public /* synthetic */ jfd(ofd ofdVar, byte b) {
        this.a = b;
        this.b = ofdVar;
    }

    @Override // mz3
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        ofd ofdVar = this.b;
        switch (b) {
            case 0:
                ofdVar.c.setScaleX(f);
                ofdVar.c.setScaleY(f);
                break;
            default:
                ofdVar.T = f2;
                break;
        }
    }
}
