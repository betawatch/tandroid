// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class cld implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fld b;
    public final /* synthetic */ eld c;

    public /* synthetic */ cld(fld fldVar, eld eldVar, byte b) {
        this.a = b;
        this.b = fldVar;
        this.c = eldVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eld eldVar = this.c;
        fld fldVar = this.b;
        switch (b) {
            case 0:
                if (((eld) fldVar.c) == eldVar) {
                    fldVar.d = null;
                    fldVar.j(eldVar);
                    break;
                }
                break;
            case 1:
                if (((eld) fldVar.c) == eldVar) {
                    cld cldVar = (cld) fldVar.d;
                    if (cldVar != null) {
                        cn.r(cldVar);
                        fldVar.d = null;
                    }
                    int i = eldVar.d;
                    if (i != 0) {
                        cld cldVar2 = new cld(fldVar, eldVar, (byte) 2);
                        fldVar.e = cldVar2;
                        cn.h3(cldVar2, 20000L);
                        uq2 uq2Var = eldVar.a;
                        ((ConnectionsManager) uq2Var.b).checkWebProxyInternal(eldVar.b, i, new dld(fldVar, eldVar));
                        break;
                    } else {
                        fldVar.j(eldVar);
                        break;
                    }
                }
                break;
            default:
                if (((eld) fldVar.c) == eldVar) {
                    fldVar.e = null;
                    fldVar.j(eldVar);
                    break;
                }
                break;
        }
    }
}
