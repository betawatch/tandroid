// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class tb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;
    public final /* synthetic */ bf c;

    public /* synthetic */ tb(fc fcVar, bf bfVar, byte b) {
        this.a = b;
        this.b = fcVar;
        this.c = bfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        switch (this.a) {
            case 0:
                final fc fcVar = this.b;
                fcVar.getClass();
                final byte b = 1;
                final bf bfVar = this.c;
                pm.h3(new Runnable() { // from class: ub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        jxb jxbVar2 = jxbVar;
                        TLObject tLObject2 = tLObject;
                        bf bfVar2 = bfVar;
                        fc fcVar2 = fcVar;
                        switch (b2) {
                            case 0:
                                fcVar2.N0(bfVar2, tLObject2, jxbVar2);
                                break;
                            default:
                                fcVar2.Q0(bfVar2, tLObject2, jxbVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final fc fcVar2 = this.b;
                final bf bfVar2 = this.c;
                pm.h3(new Runnable() { // from class: ub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        jxb jxbVar2 = jxbVar;
                        TLObject tLObject2 = tLObject;
                        bf bfVar22 = bfVar2;
                        fc fcVar22 = fcVar2;
                        switch (b22) {
                            case 0:
                                fcVar22.N0(bfVar22, tLObject2, jxbVar2);
                                break;
                            default:
                                fcVar22.Q0(bfVar22, tLObject2, jxbVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
