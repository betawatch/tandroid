// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class tcd extends TLObject {
    public ArrayList<ucd> attributes = new ArrayList<>();
    public String author;
    public vjc cached_page;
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

    public static tcd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        tcd iddVar;
        switch (i) {
            case -2054908813:
                iddVar = new idd();
                break;
            case -1558273867:
                iddVar = new mdd();
                iddVar.hash = 0;
                break;
            case -1328464313:
                iddVar = new jdd();
                break;
            case -981018084:
                iddVar = new kdd();
                break;
            case -897446185:
                iddVar = new ndd();
                iddVar.hash = 0;
                break;
            case TLRPC.TL_webPageUrlPending.constructor /* -736472729 */:
                iddVar = new TLRPC.TL_webPageUrlPending();
                break;
            case edd.constructor /* -392411726 */:
                iddVar = new edd();
                break;
            case -350980120:
                iddVar = new gdd();
                break;
            case TLRPC.TL_webPage_layer107.constructor /* -94051982 */:
                iddVar = new TLRPC.TL_webPage_layer107();
                break;
            case 555358088:
                iddVar = new fdd();
                break;
            case 1594340540:
                iddVar = new ldd();
                break;
            case 1930545681:
                iddVar = new hdd();
                break;
            default:
                iddVar = null;
                break;
        }
        return (tcd) TLObject.TLdeserialize("WebPage", iddVar, inputSerializedData, i, z);
    }
}
