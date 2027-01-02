// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class u9d extends TLObject {
    public int dc_id;
    public boolean has_video;
    public boolean personal;
    public TLRPC.FileLocation photo_big;
    public long photo_id;
    public TLRPC.FileLocation photo_small;
    public BitmapDrawable strippedBitmap;
    public byte[] stripped_thumb;

    public static u9d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject v9dVar;
        switch (i) {
            case v9d.constructor /* -2100168954 */:
                v9dVar = new v9d();
                break;
            case TLRPC.TL_userProfilePhoto_old.constructor /* -1727196013 */:
                v9dVar = new TLRPC.TL_userProfilePhoto_old();
                break;
            case TLRPC.TL_userProfilePhoto_layer127.constructor /* -865771401 */:
                v9dVar = new TLRPC.TL_userProfilePhoto_layer127();
                break;
            case TLRPC.TL_userProfilePhoto_layer97.constructor /* -715532088 */:
                v9dVar = new TLRPC.TL_userProfilePhoto_layer97();
                break;
            case TLRPC.TL_userProfilePhoto_layer115.constructor /* -321430132 */:
                v9dVar = new TLRPC.TL_userProfilePhoto_layer115();
                break;
            case 1326562017:
                v9dVar = new w9d();
                break;
            case TLRPC.TL_userProfilePhoto_layer126.constructor /* 1775479590 */:
                v9dVar = new TLRPC.TL_userProfilePhoto_layer126();
                break;
            default:
                v9dVar = null;
                break;
        }
        return (u9d) TLObject.TLdeserialize("UserProfilePhoto", v9dVar, inputSerializedData, i, z);
    }
}
