// default package

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ibd extends TLObject {
    public long access_hash;
    public boolean creator;
    public boolean dark;
    public TLRPC.Document document;
    public int flags;
    public long id;
    public boolean isDefault;
    public boolean pattern;
    public jbd settings;
    public String slug;
    public Bitmap stripedThumb;
    public Drawable thumbDrawable;
    public String uploadingImage;

    public static ibd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        ibd obdVar;
        switch (i) {
            case -1963717851:
                obdVar = new obd();
                obdVar.id = 0L;
                break;
            case mbd.constructor /* -1539849235 */:
                obdVar = new mbd();
                break;
            case -528465642:
                obdVar = new nbd();
                break;
            case TLRPC.TL_wallPaper_layer94.constructor /* -263220756 */:
                obdVar = new TLRPC.TL_wallPaper_layer94();
                break;
            default:
                obdVar = null;
                break;
        }
        return (ibd) TLObject.TLdeserialize("WallPaper", obdVar, inputSerializedData, i, z);
    }
}
