// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class d5d extends TLObject {
    public ArrayList<TLRPC.WebPageAttribute> attributes = new ArrayList<>();
    public String author;
    public xjc cached_page;
    public int date;
    public String description;
    public String display_url;
    public String displayedText;
    public TLRPC.Document document;
    public int embed_height;
    public String embed_url;
    public int embed_width;
    public int flags;
    public int hash;
    public long id;
    public TLRPC.Photo photo;
    public String site_name;
    public String title;
    public String type;
    public String url;
    public boolean video_cover_photo;

    public static d5d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject i5dVar;
        switch (i) {
            case -2054908813:
                i5dVar = new i5d();
                break;
            case TLRPC.TL_webPage_old.constructor /* -1558273867 */:
                i5dVar = new TLRPC.TL_webPage_old();
                break;
            case -1328464313:
                i5dVar = new j5d();
                break;
            case -981018084:
                i5dVar = new k5d();
                break;
            case TLRPC.TL_webPage_layer58.constructor /* -897446185 */:
                i5dVar = new TLRPC.TL_webPage_layer58();
                break;
            case TLRPC.TL_webPageUrlPending.constructor /* -736472729 */:
                i5dVar = new TLRPC.TL_webPageUrlPending();
                break;
            case e5d.constructor /* -392411726 */:
                i5dVar = new e5d();
                break;
            case -350980120:
                i5dVar = new g5d();
                break;
            case TLRPC.TL_webPage_layer107.constructor /* -94051982 */:
                i5dVar = new TLRPC.TL_webPage_layer107();
                break;
            case 555358088:
                i5dVar = new f5d();
                break;
            case 1594340540:
                i5dVar = new l5d();
                break;
            case 1930545681:
                i5dVar = new h5d();
                break;
            default:
                i5dVar = null;
                break;
        }
        return (d5d) TLObject.TLdeserialize("WebPage", i5dVar, inputSerializedData, i, z);
    }
}
