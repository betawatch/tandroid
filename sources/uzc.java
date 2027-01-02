// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class uzc extends TLObject {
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
    public ArrayList<qnc> thumbs = new ArrayList<>();
    public String title;

    public static uzc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        b0d c0dVar;
        switch (i) {
            case -1482409193:
                c0dVar = new c0d((byte) 1);
                break;
            case TLRPC.TL_stickerSet_layer75.constructor /* -852477119 */:
                c0dVar = new TLRPC.TL_stickerSet_layer75();
                break;
            case -673242758:
                c0dVar = new e0d();
                break;
            case -290164953:
                c0dVar = new c0d((byte) 0);
                break;
            case b0d.constructor /* 768691932 */:
                c0dVar = new b0d();
                break;
            case 1088567208:
                c0dVar = new d0d();
                c0dVar.thumb_version = 0;
                break;
            case 1434820921:
                c0dVar = new c0d((byte) 2);
                break;
            case 1787870391:
                c0dVar = new c0d((byte) 3);
                break;
            default:
                c0dVar = null;
                break;
        }
        return (uzc) TLObject.TLdeserialize("StickerSet", c0dVar, inputSerializedData, i, z);
    }
}
