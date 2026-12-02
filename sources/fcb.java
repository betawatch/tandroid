// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gcb b;

    public /* synthetic */ fcb(gcb gcbVar, byte b) {
        this.a = b;
        this.b = gcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gcb gcbVar = this.b;
        switch (b) {
            case 0:
                hcb hcbVar = gcbVar.v;
                hcbVar.s = 0;
                hcbVar.requestLayout();
                icb icbVar = hcbVar.L;
                icbVar.L(icbVar.getWidth(), icbVar.getHeight());
                icbVar.requestLayout();
                break;
            case 1:
                hcb hcbVar2 = gcbVar.v;
                hcbVar2.s = 0;
                hcbVar2.requestLayout();
                icb icbVar2 = hcbVar2.L;
                icbVar2.L(icbVar2.getWidth(), icbVar2.getHeight());
                icbVar2.requestLayout();
                break;
            case 2:
                gcbVar.v.post(new fcb(gcbVar, (byte) 3));
                break;
            default:
                gcbVar.v.y = true;
                break;
        }
    }
}
