// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w5b b;

    public /* synthetic */ g5b(w5b w5bVar, byte b) {
        this.a = b;
        this.b = w5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w5b w5bVar = this.b;
        switch (b) {
            case 0:
                w5bVar.J1 = true;
                w5bVar.z0(null);
                ol.e3(new g5b(w5bVar, (byte) 1), 240L);
                break;
            case 1:
                w5bVar.dismiss();
                break;
            default:
                l5b l5bVar = w5bVar.o1;
                l5bVar.G = false;
                l5bVar.invalidate();
                break;
        }
    }
}
