// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
