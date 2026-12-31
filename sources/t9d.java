// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class t9d extends TLObject {
    public boolean by_me;
    public int expires;

    public static t9d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_userStatusHidden;
        switch (i) {
            case TLRPC.TL_userStatusHidden.constructor /* -813865807 */:
                tL_userStatusHidden = new TLRPC.TL_userStatusHidden();
                break;
            case -496024847:
                tL_userStatusHidden = new cad();
                break;
            case -306628279:
                tL_userStatusHidden = new aad();
                break;
            case 9203775:
                tL_userStatusHidden = new z9d();
                break;
            case 129960444:
                tL_userStatusHidden = new y9d();
                break;
            case 164646985:
                tL_userStatusHidden = new u9d();
                break;
            case 1410997530:
                tL_userStatusHidden = new x9d();
                break;
            case 1703516023:
                tL_userStatusHidden = new v9d();
                break;
            case 2011940674:
                tL_userStatusHidden = new w9d();
                break;
            case 2065268168:
                tL_userStatusHidden = new bad();
                break;
            default:
                tL_userStatusHidden = null;
                break;
        }
        return (t9d) TLObject.TLdeserialize("UserStatus", tL_userStatusHidden, inputSerializedData, i, z);
    }
}
