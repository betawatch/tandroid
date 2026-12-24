// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class lmd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ omd b;
    public final /* synthetic */ nmd c;

    public /* synthetic */ lmd(omd omdVar, nmd nmdVar, byte b) {
        this.a = b;
        this.b = omdVar;
        this.c = nmdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nmd nmdVar = this.c;
        omd omdVar = this.b;
        switch (b) {
            case 0:
                if (((nmd) omdVar.c) == nmdVar) {
                    omdVar.d = null;
                    omdVar.j(nmdVar);
                    break;
                }
                break;
            case 1:
                if (((nmd) omdVar.c) == nmdVar) {
                    lmd lmdVar = (lmd) omdVar.d;
                    if (lmdVar != null) {
                        cn.r(lmdVar);
                        omdVar.d = null;
                    }
                    int i = nmdVar.d;
                    if (i != 0) {
                        lmd lmdVar2 = new lmd(omdVar, nmdVar, (byte) 2);
                        omdVar.e = lmdVar2;
                        cn.h3(lmdVar2, 20000L);
                        wq2 wq2Var = nmdVar.a;
                        ((ConnectionsManager) wq2Var.b).checkWebProxyInternal(nmdVar.b, i, new mmd(omdVar, nmdVar));
                        break;
                    } else {
                        omdVar.j(nmdVar);
                        break;
                    }
                }
                break;
            default:
                if (((nmd) omdVar.c) == nmdVar) {
                    omdVar.e = null;
                    omdVar.j(nmdVar);
                    break;
                }
                break;
        }
    }
}
