// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ecb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fcb b;

    public /* synthetic */ ecb(fcb fcbVar, byte b) {
        this.a = b;
        this.b = fcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fcb fcbVar = this.b;
        switch (b) {
            case 0:
                gcb gcbVar = fcbVar.v;
                gcbVar.s = 0;
                gcbVar.requestLayout();
                hcb hcbVar = gcbVar.L;
                hcbVar.L(hcbVar.getWidth(), hcbVar.getHeight());
                hcbVar.requestLayout();
                break;
            case 1:
                gcb gcbVar2 = fcbVar.v;
                gcbVar2.s = 0;
                gcbVar2.requestLayout();
                hcb hcbVar2 = gcbVar2.L;
                hcbVar2.L(hcbVar2.getWidth(), hcbVar2.getHeight());
                hcbVar2.requestLayout();
                break;
            case 2:
                fcbVar.v.post(new ecb(fcbVar, (byte) 3));
                break;
            default:
                fcbVar.v.y = true;
                break;
        }
    }
}
