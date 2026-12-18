// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ks3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ yvc c;

    public /* synthetic */ ks3(yvc yvcVar, String str) {
        this.c = yvcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                yvcVar.a(str);
                break;
            default:
                cm.f3(new of9(yvcVar, se9.c(str, cm.M(240.0f), ma4.c, 0.75f, null), (byte) 3));
                break;
        }
    }

    public /* synthetic */ ks3(String str, yvc yvcVar) {
        this.b = str;
        this.c = yvcVar;
    }
}
