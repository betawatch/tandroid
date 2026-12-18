// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk b;
    public final /* synthetic */ ee c;
    public final /* synthetic */ e d;

    public /* synthetic */ nf(dk dkVar, ee eeVar, e eVar, byte b) {
        this.a = b;
        this.b = dkVar;
        this.c = eeVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ee eeVar = this.c;
        dk dkVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new nf(dkVar, eeVar, eVar, (byte) 1));
                break;
            default:
                ek.b0(dkVar, eeVar, eVar);
                break;
        }
    }
}
