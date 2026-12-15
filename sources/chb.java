// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class chb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dhb b;

    public /* synthetic */ chb(dhb dhbVar, byte b) {
        this.a = b;
        this.b = dhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dhb dhbVar = this.b;
        switch (b) {
            case 0:
                ehb ehbVar = dhbVar.v;
                ehbVar.s = 0;
                ehbVar.requestLayout();
                fhb fhbVar = ehbVar.L;
                fhbVar.L(fhbVar.getWidth(), fhbVar.getHeight());
                fhbVar.requestLayout();
                break;
            case 1:
                ehb ehbVar2 = dhbVar.v;
                ehbVar2.s = 0;
                ehbVar2.requestLayout();
                fhb fhbVar2 = ehbVar2.L;
                fhbVar2.L(fhbVar2.getWidth(), fhbVar2.getHeight());
                fhbVar2.requestLayout();
                break;
            case 2:
                dhbVar.v.post(new chb(dhbVar, (byte) 3));
                break;
            default:
                dhbVar.v.y = true;
                break;
        }
    }
}
