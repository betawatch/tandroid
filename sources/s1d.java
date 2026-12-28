// default package

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class s1d extends TLObject {
    public long access_hash;
    public boolean creator;
    public boolean dark;
    public TLRPC.Document document;
    public int flags;
    public long id;
    public boolean isDefault;
    public boolean pattern;
    public t1d settings;
    public String slug;
    public Bitmap stripedThumb;
    public Drawable thumbDrawable;
    public String uploadingImage;

    public static s1d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_wallPaperNoFile_layer128;
        switch (i) {
            case TLRPC.TL_wallPaperNoFile_layer128.constructor /* -1963717851 */:
                tL_wallPaperNoFile_layer128 = new TLRPC.TL_wallPaperNoFile_layer128();
                break;
            case w1d.constructor /* -1539849235 */:
                tL_wallPaperNoFile_layer128 = new w1d();
                break;
            case x1d.constructor /* -528465642 */:
                tL_wallPaperNoFile_layer128 = new x1d();
                break;
            case TLRPC.TL_wallPaper_layer94.constructor /* -263220756 */:
                tL_wallPaperNoFile_layer128 = new TLRPC.TL_wallPaper_layer94();
                break;
            default:
                tL_wallPaperNoFile_layer128 = null;
                break;
        }
        return (s1d) TLObject.TLdeserialize("WallPaper", tL_wallPaperNoFile_layer128, inputSerializedData, i, z);
    }
}
