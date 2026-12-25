// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class dba implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;

    public /* synthetic */ dba(hba hbaVar, byte b) {
        this.a = b;
        this.b = hbaVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                gba gbaVar = (gba) obj;
                hbaVar.L = null;
                hbaVar.I = gbaVar;
                hbaVar.H = gbaVar != null;
                hbaVar.a();
                hbaVar.invalidate();
                dtb dtbVar = hbaVar.b;
                if (dtbVar != null) {
                    dtbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                gba gbaVar2 = hbaVar.I;
                if (gbaVar2 != null || eVar == null) {
                    gbaVar2.c(eVar);
                    break;
                }
        }
    }
}
