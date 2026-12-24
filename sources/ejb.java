// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ejb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ujb b;

    public /* synthetic */ ejb(ujb ujbVar, byte b) {
        this.a = b;
        this.b = ujbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ujb ujbVar = this.b;
        switch (b) {
            case 0:
                ujbVar.M1 = true;
                ujbVar.A0(null);
                cn.h3(new ejb(ujbVar, (byte) 1), 240L);
                break;
            case 1:
                ujbVar.dismiss();
                break;
            default:
                jjb jjbVar = ujbVar.r1;
                jjbVar.J = false;
                jjbVar.invalidate();
                break;
        }
    }
}
