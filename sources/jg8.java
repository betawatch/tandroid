// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bmb b;

    public /* synthetic */ jg8(bmb bmbVar, byte b) {
        this.a = b;
        this.b = bmbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bmb bmbVar = this.b;
        switch (b) {
            case 0:
                bmbVar.dismiss();
                break;
            case 1:
                bmbVar.dismiss();
                break;
            default:
                bmbVar.onBackPressed();
                break;
        }
    }
}
