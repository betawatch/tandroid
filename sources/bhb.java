// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bhb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ chb b;

    public /* synthetic */ bhb(chb chbVar, byte b) {
        this.a = b;
        this.b = chbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        chb chbVar = this.b;
        switch (b) {
            case 0:
                dhb dhbVar = chbVar.v;
                dhbVar.s = 0;
                dhbVar.requestLayout();
                ehb ehbVar = dhbVar.L;
                ehbVar.L(ehbVar.getWidth(), ehbVar.getHeight());
                ehbVar.requestLayout();
                break;
            case 1:
                dhb dhbVar2 = chbVar.v;
                dhbVar2.s = 0;
                dhbVar2.requestLayout();
                ehb ehbVar2 = dhbVar2.L;
                ehbVar2.L(ehbVar2.getWidth(), ehbVar2.getHeight());
                ehbVar2.requestLayout();
                break;
            case 2:
                chbVar.v.post(new bhb(chbVar, (byte) 3));
                break;
            default:
                chbVar.v.y = true;
                break;
        }
    }
}
