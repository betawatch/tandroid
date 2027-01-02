// default package

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class mbd extends TLObject {
    public long access_hash;
    public boolean creator;
    public boolean dark;
    public dsb document;
    public int flags;
    public long id;
    public boolean isDefault;
    public boolean pattern;
    public nbd settings;
    public String slug;
    public Bitmap stripedThumb;
    public Drawable thumbDrawable;
    public String uploadingImage;

    public static mbd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        mbd sbdVar;
        switch (i) {
            case -1963717851:
                sbdVar = new sbd();
                sbdVar.id = 0L;
                break;
            case qbd.constructor /* -1539849235 */:
                sbdVar = new qbd();
                break;
            case -528465642:
                sbdVar = new rbd();
                break;
            case TLRPC.TL_wallPaper_layer94.constructor /* -263220756 */:
                sbdVar = new TLRPC.TL_wallPaper_layer94();
                break;
            default:
                sbdVar = null;
                break;
        }
        return (mbd) TLObject.TLdeserialize("WallPaper", sbdVar, inputSerializedData, i, z);
    }
}
