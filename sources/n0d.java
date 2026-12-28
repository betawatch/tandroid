// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class n0d extends TLObject {
    public boolean by_me;
    public int expires;

    public static n0d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_userStatusHidden;
        switch (i) {
            case TLRPC.TL_userStatusHidden.constructor /* -813865807 */:
                tL_userStatusHidden = new TLRPC.TL_userStatusHidden();
                break;
            case -496024847:
                tL_userStatusHidden = new w0d();
                break;
            case -306628279:
                tL_userStatusHidden = new u0d();
                break;
            case 9203775:
                tL_userStatusHidden = new t0d();
                break;
            case 129960444:
                tL_userStatusHidden = new s0d();
                break;
            case 164646985:
                tL_userStatusHidden = new o0d();
                break;
            case 1410997530:
                tL_userStatusHidden = new r0d();
                break;
            case 1703516023:
                tL_userStatusHidden = new p0d();
                break;
            case 2011940674:
                tL_userStatusHidden = new q0d();
                break;
            case 2065268168:
                tL_userStatusHidden = new v0d();
                break;
            default:
                tL_userStatusHidden = null;
                break;
        }
        return (n0d) TLObject.TLdeserialize("UserStatus", tL_userStatusHidden, inputSerializedData, i, z);
    }
}
