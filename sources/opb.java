// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class opb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ppb b;

    public /* synthetic */ opb(ppb ppbVar, byte b) {
        this.a = b;
        this.b = ppbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ppb ppbVar = this.b;
        switch (b) {
            case 0:
                qpb qpbVar = ppbVar.v;
                qpbVar.s = 0;
                qpbVar.requestLayout();
                rpb rpbVar = qpbVar.O;
                rpbVar.L(rpbVar.getWidth(), rpbVar.getHeight());
                rpbVar.requestLayout();
                break;
            case 1:
                qpb qpbVar2 = ppbVar.v;
                qpbVar2.s = 0;
                qpbVar2.requestLayout();
                rpb rpbVar2 = qpbVar2.O;
                rpbVar2.L(rpbVar2.getWidth(), rpbVar2.getHeight());
                rpbVar2.requestLayout();
                break;
            case 2:
                ppbVar.v.post(new opb(ppbVar, (byte) 3));
                break;
            default:
                ppbVar.v.y = true;
                break;
        }
    }
}
