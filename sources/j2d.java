// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class j2d extends TLObject {
    public ArrayList<TLRPC.WebPageAttribute> attributes = new ArrayList<>();
    public String author;
    public fhc cached_page;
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

    public static j2d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject o2dVar;
        switch (i) {
            case -2054908813:
                o2dVar = new o2d();
                break;
            case TLRPC.TL_webPage_old.constructor /* -1558273867 */:
                o2dVar = new TLRPC.TL_webPage_old();
                break;
            case -1328464313:
                o2dVar = new p2d();
                break;
            case -981018084:
                o2dVar = new q2d();
                break;
            case TLRPC.TL_webPage_layer58.constructor /* -897446185 */:
                o2dVar = new TLRPC.TL_webPage_layer58();
                break;
            case TLRPC.TL_webPageUrlPending.constructor /* -736472729 */:
                o2dVar = new TLRPC.TL_webPageUrlPending();
                break;
            case k2d.constructor /* -392411726 */:
                o2dVar = new k2d();
                break;
            case -350980120:
                o2dVar = new m2d();
                break;
            case TLRPC.TL_webPage_layer107.constructor /* -94051982 */:
                o2dVar = new TLRPC.TL_webPage_layer107();
                break;
            case 555358088:
                o2dVar = new l2d();
                break;
            case 1594340540:
                o2dVar = new r2d();
                break;
            case 1930545681:
                o2dVar = new n2d();
                break;
            default:
                o2dVar = null;
                break;
        }
        return (j2d) TLObject.TLdeserialize("WebPage", o2dVar, inputSerializedData, i, z);
    }
}
