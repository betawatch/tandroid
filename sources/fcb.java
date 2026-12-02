// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
