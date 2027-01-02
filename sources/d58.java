// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d58 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ d58(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final m mVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new i58(mVar, bvbVar, tLObject, b2));
                break;
            case 1:
                pm.h3(new Runnable() { // from class: l58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        m mVar2 = mVar;
                        switch (b3) {
                            case 0:
                                mVar2.y0(tLObject2);
                                break;
                            default:
                                mVar2.A0(tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 2:
                pm.h3(new j58(mVar, bvbVar, b2));
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: l58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        m mVar2 = mVar;
                        switch (b32) {
                            case 0:
                                mVar2.y0(tLObject2);
                                break;
                            default:
                                mVar2.A0(tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
