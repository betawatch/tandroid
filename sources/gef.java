// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gef implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mef b;

    public /* synthetic */ gef(mef mefVar, byte b) {
        this.a = b;
        this.b = mefVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final mef mefVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() { // from class: jef
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        mef mefVar2 = mefVar;
                        switch (b4) {
                            case 0:
                                mefVar2.r0(bvbVar2, tLObject2);
                                break;
                            default:
                                mefVar2.s0(bvbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                pm.h3(new ief(mefVar, bvbVar, b2));
                break;
            case 2:
                pm.h3(new ief(mefVar, bvbVar, b3));
                break;
            case 3:
                pm.h3(new ief(mefVar, bvbVar, (byte) 3));
                break;
            default:
                mefVar.getClass();
                pm.h3(new Runnable() { // from class: jef
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        mef mefVar2 = mefVar;
                        switch (b4) {
                            case 0:
                                mefVar2.r0(bvbVar2, tLObject2);
                                break;
                            default:
                                mefVar2.s0(bvbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
