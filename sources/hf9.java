// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hf9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ yvc c;
    public final /* synthetic */ e d;

    public /* synthetic */ hf9(String str, yvc yvcVar, e eVar) {
        this.b = str;
        this.c = yvcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        yvc yvcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                jf9.p(eVar, 0, new hf9(str, yvcVar, eVar));
                break;
            default:
                if (str == null) {
                    d51.b0(eVar).N(on6.M0(2131745465, null), on6.M0(2131751064, null)).j();
                    break;
                } else {
                    yvcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ hf9(e eVar, String str, yvc yvcVar) {
        this.d = eVar;
        this.b = str;
        this.c = yvcVar;
    }
}
