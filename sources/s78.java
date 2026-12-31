// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s78 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ s78(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final m mVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new x78(mVar, jxbVar, tLObject, (byte) 0));
                break;
            case 1:
                pm.h3(new Runnable() { // from class: a88
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        m mVar2 = mVar;
                        switch (b3) {
                            case 0:
                                mVar2.x0(tLObject2);
                                break;
                            default:
                                mVar2.z0(tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 2:
                pm.h3(new y78(mVar, jxbVar, (byte) 0));
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: a88
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        m mVar2 = mVar;
                        switch (b32) {
                            case 0:
                                mVar2.x0(tLObject2);
                                break;
                            default:
                                mVar2.z0(tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
