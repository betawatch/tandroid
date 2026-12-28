// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bwf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ewf b;
    public final /* synthetic */ dwf c;

    public /* synthetic */ bwf(ewf ewfVar, dwf dwfVar, byte b) {
        this.a = b;
        this.b = ewfVar;
        this.c = dwfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dwf dwfVar = this.c;
        ewf ewfVar = this.b;
        switch (b) {
            case 0:
                if (((dwf) ewfVar.c) == dwfVar) {
                    ewfVar.d = null;
                    ewfVar.l(dwfVar);
                    break;
                }
                break;
            case 1:
                if (((dwf) ewfVar.c) == dwfVar) {
                    bwf bwfVar = (bwf) ewfVar.d;
                    if (bwfVar != null) {
                        nm.r(bwfVar);
                        ewfVar.d = null;
                    }
                    int i = dwfVar.d;
                    if (i != 0) {
                        bwf bwfVar2 = new bwf(ewfVar, dwfVar, (byte) 2);
                        ewfVar.e = bwfVar2;
                        nm.i3(bwfVar2, 20000L);
                        zn2 zn2Var = dwfVar.a;
                        ((ConnectionsManager) zn2Var.b).checkWebProxyInternal(dwfVar.b, i, new cwf(ewfVar, dwfVar));
                        break;
                    } else {
                        ewfVar.l(dwfVar);
                        break;
                    }
                }
                break;
            default:
                if (((dwf) ewfVar.c) == dwfVar) {
                    ewfVar.e = null;
                    ewfVar.l(dwfVar);
                    break;
                }
                break;
        }
    }
}
