// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class q9d extends TLObject {
    public int dc_id;
    public int flags;
    public boolean has_video;
    public boolean personal;
    public TLRPC.FileLocation photo_big;
    public long photo_id;
    public TLRPC.FileLocation photo_small;
    public BitmapDrawable strippedBitmap;
    public byte[] stripped_thumb;

    public static q9d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject r9dVar;
        switch (i) {
            case r9d.constructor /* -2100168954 */:
                r9dVar = new r9d();
                break;
            case TLRPC.TL_userProfilePhoto_old.constructor /* -1727196013 */:
                r9dVar = new TLRPC.TL_userProfilePhoto_old();
                break;
            case TLRPC.TL_userProfilePhoto_layer127.constructor /* -865771401 */:
                r9dVar = new TLRPC.TL_userProfilePhoto_layer127();
                break;
            case TLRPC.TL_userProfilePhoto_layer97.constructor /* -715532088 */:
                r9dVar = new TLRPC.TL_userProfilePhoto_layer97();
                break;
            case TLRPC.TL_userProfilePhoto_layer115.constructor /* -321430132 */:
                r9dVar = new TLRPC.TL_userProfilePhoto_layer115();
                break;
            case 1326562017:
                r9dVar = new s9d();
                break;
            case TLRPC.TL_userProfilePhoto_layer126.constructor /* 1775479590 */:
                r9dVar = new TLRPC.TL_userProfilePhoto_layer126();
                break;
            default:
                r9dVar = null;
                break;
        }
        return (q9d) TLObject.TLdeserialize("UserProfilePhoto", r9dVar, inputSerializedData, i, z);
    }
}
