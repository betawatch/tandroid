// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ghb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ whb b;

    public /* synthetic */ ghb(whb whbVar, byte b) {
        this.a = b;
        this.b = whbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        whb whbVar = this.b;
        switch (b) {
            case 0:
                whbVar.M1 = true;
                whbVar.y0(null);
                cm.g3(new ghb(whbVar, (byte) 1), 240L);
                break;
            case 1:
                whbVar.dismiss();
                break;
            default:
                lhb lhbVar = whbVar.r1;
                lhbVar.J = false;
                lhbVar.invalidate();
                break;
        }
    }
}
