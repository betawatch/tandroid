// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hef implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nef b;

    public /* synthetic */ hef(nef nefVar, byte b) {
        this.a = b;
        this.b = nefVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final nef nefVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() { // from class: kef
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        nef nefVar2 = nefVar;
                        switch (b4) {
                            case 0:
                                nefVar2.q0(jxbVar2, tLObject2);
                                break;
                            default:
                                nefVar2.r0(jxbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                pm.h3(new jef(nefVar, jxbVar, b2));
                break;
            case 2:
                pm.h3(new jef(nefVar, jxbVar, b3));
                break;
            case 3:
                pm.h3(new jef(nefVar, jxbVar, (byte) 3));
                break;
            default:
                nefVar.getClass();
                pm.h3(new Runnable() { // from class: kef
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        nef nefVar2 = nefVar;
                        switch (b4) {
                            case 0:
                                nefVar2.q0(jxbVar2, tLObject2);
                                break;
                            default:
                                nefVar2.r0(jxbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
