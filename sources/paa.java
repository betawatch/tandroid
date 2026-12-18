// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class paa implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ taa b;

    public /* synthetic */ paa(taa taaVar, byte b) {
        this.a = b;
        this.b = taaVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        taa taaVar = this.b;
        switch (b) {
            case 0:
                saa saaVar = (saa) obj;
                taaVar.L = null;
                taaVar.I = saaVar;
                taaVar.H = saaVar != null;
                taaVar.a();
                taaVar.invalidate();
                zrb zrbVar = taaVar.b;
                if (zrbVar != null) {
                    zrbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                saa saaVar2 = taaVar.I;
                if (saaVar2 != null || eVar == null) {
                    saaVar2.c(eVar);
                    break;
                }
        }
    }
}
