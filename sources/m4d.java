// default package

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class m4d extends TLObject {
    public long access_hash;
    public boolean creator;
    public boolean dark;
    public TLRPC.Document document;
    public int flags;
    public long id;
    public boolean isDefault;
    public boolean pattern;
    public n4d settings;
    public String slug;
    public Bitmap stripedThumb;
    public Drawable thumbDrawable;
    public String uploadingImage;

    public static m4d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_wallPaperNoFile_layer128;
        switch (i) {
            case TLRPC.TL_wallPaperNoFile_layer128.constructor /* -1963717851 */:
                tL_wallPaperNoFile_layer128 = new TLRPC.TL_wallPaperNoFile_layer128();
                break;
            case q4d.constructor /* -1539849235 */:
                tL_wallPaperNoFile_layer128 = new q4d();
                break;
            case r4d.constructor /* -528465642 */:
                tL_wallPaperNoFile_layer128 = new r4d();
                break;
            case TLRPC.TL_wallPaper_layer94.constructor /* -263220756 */:
                tL_wallPaperNoFile_layer128 = new TLRPC.TL_wallPaper_layer94();
                break;
            default:
                tL_wallPaperNoFile_layer128 = null;
                break;
        }
        return (m4d) TLObject.TLdeserialize("WallPaper", tL_wallPaperNoFile_layer128, inputSerializedData, i, z);
    }
}
