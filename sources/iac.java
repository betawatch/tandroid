// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iac implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rac b;

    public /* synthetic */ iac(rac racVar, byte b) {
        this.a = b;
        this.b = racVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final rac racVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() { // from class: kac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rac racVar2 = racVar;
                        switch (b4) {
                            case 0:
                                racVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                racVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                hm.c3(new lac(racVar, tL_error, b2));
                break;
            case 2:
                hm.c3(new lac(racVar, tL_error, b3));
                break;
            case 3:
                hm.c3(new lac(racVar, tL_error, (byte) 2));
                break;
            default:
                racVar.getClass();
                hm.c3(new Runnable() { // from class: kac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rac racVar2 = racVar;
                        switch (b4) {
                            case 0:
                                racVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                racVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
