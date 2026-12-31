// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class rzc extends TLObject {
    public long access_hash;
    public boolean archived;
    public boolean channel_emoji_status;
    public int count;
    public boolean creator;
    public boolean emojis;
    public int flags;
    public boolean gifs;
    public int hash;
    public long id;
    public boolean installed;
    public int installed_date;
    public boolean masks;
    public boolean official;
    public String short_name;
    public boolean text_color;
    public int thumb_dc_id;
    public long thumb_document_id;
    public int thumb_version;
    public ArrayList<TLRPC.PhotoSize> thumbs = new ArrayList<>();
    public String title;

    public static rzc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject a0dVar;
        switch (i) {
            case -1482409193:
                a0dVar = new a0d((byte) 0);
                break;
            case TLRPC.TL_stickerSet_layer75.constructor /* -852477119 */:
                a0dVar = new TLRPC.TL_stickerSet_layer75();
                break;
            case -673242758:
                a0dVar = new zzc();
                break;
            case TLRPC.TL_stickerSet_layer121.constructor /* -290164953 */:
                a0dVar = new TLRPC.TL_stickerSet_layer121();
                break;
            case yzc.constructor /* 768691932 */:
                a0dVar = new yzc();
                break;
            case TLRPC.TL_stickerSet_layer126.constructor /* 1088567208 */:
                a0dVar = new TLRPC.TL_stickerSet_layer126();
                break;
            case 1434820921:
                a0dVar = new a0d((byte) 1);
                break;
            case TLRPC.TL_stickerSet_layer97.constructor /* 1787870391 */:
                a0dVar = new TLRPC.TL_stickerSet_layer97();
                break;
            default:
                a0dVar = null;
                break;
        }
        return (rzc) TLObject.TLdeserialize("StickerSet", a0dVar, inputSerializedData, i, z);
    }
}
