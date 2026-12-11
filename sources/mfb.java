// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class mfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nfb b;

    public /* synthetic */ mfb(nfb nfbVar, byte b) {
        this.a = b;
        this.b = nfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nfb nfbVar = this.b;
        switch (b) {
            case 0:
                ofb ofbVar = nfbVar.v;
                ofbVar.s = 0;
                ofbVar.requestLayout();
                pfb pfbVar = ofbVar.L;
                pfbVar.L(pfbVar.getWidth(), pfbVar.getHeight());
                pfbVar.requestLayout();
                break;
            case 1:
                ofb ofbVar2 = nfbVar.v;
                ofbVar2.s = 0;
                ofbVar2.requestLayout();
                pfb pfbVar2 = ofbVar2.L;
                pfbVar2.L(pfbVar2.getWidth(), pfbVar2.getHeight());
                pfbVar2.requestLayout();
                break;
            case 2:
                nfbVar.v.post(new mfb(nfbVar, (byte) 3));
                break;
            default:
                nfbVar.v.y = true;
                break;
        }
    }
}
