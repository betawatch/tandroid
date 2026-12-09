// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sfb b;

    public /* synthetic */ rfb(sfb sfbVar, byte b) {
        this.a = b;
        this.b = sfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sfb sfbVar = this.b;
        switch (b) {
            case 0:
                tfb tfbVar = sfbVar.v;
                tfbVar.s = 0;
                tfbVar.requestLayout();
                ufb ufbVar = tfbVar.L;
                ufbVar.L(ufbVar.getWidth(), ufbVar.getHeight());
                ufbVar.requestLayout();
                break;
            case 1:
                tfb tfbVar2 = sfbVar.v;
                tfbVar2.s = 0;
                tfbVar2.requestLayout();
                ufb ufbVar2 = tfbVar2.L;
                ufbVar2.L(ufbVar2.getWidth(), ufbVar2.getHeight());
                ufbVar2.requestLayout();
                break;
            case 2:
                sfbVar.v.post(new rfb(sfbVar, (byte) 3));
                break;
            default:
                sfbVar.v.y = true;
                break;
        }
    }
}
