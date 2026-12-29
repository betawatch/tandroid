// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class h3d extends TLObject {
    public boolean by_me;
    public int expires;

    public static h3d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_userStatusHidden;
        switch (i) {
            case TLRPC.TL_userStatusHidden.constructor /* -813865807 */:
                tL_userStatusHidden = new TLRPC.TL_userStatusHidden();
                break;
            case -496024847:
                tL_userStatusHidden = new q3d();
                break;
            case -306628279:
                tL_userStatusHidden = new o3d();
                break;
            case 9203775:
                tL_userStatusHidden = new n3d();
                break;
            case 129960444:
                tL_userStatusHidden = new m3d();
                break;
            case 164646985:
                tL_userStatusHidden = new i3d();
                break;
            case 1410997530:
                tL_userStatusHidden = new l3d();
                break;
            case 1703516023:
                tL_userStatusHidden = new j3d();
                break;
            case 2011940674:
                tL_userStatusHidden = new k3d();
                break;
            case 2065268168:
                tL_userStatusHidden = new p3d();
                break;
            default:
                tL_userStatusHidden = null;
                break;
        }
        return (h3d) TLObject.TLdeserialize("UserStatus", tL_userStatusHidden, inputSerializedData, i, z);
    }
}
