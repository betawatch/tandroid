// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class mfc extends TLObject {
    public String address;
    public String attachPath;
    public byte[] bytes;
    public String captionLegacy;
    public String currency;
    public String description;
    public TLRPC.Document document;
    public String first_name;
    public int flags;
    public boolean force_large_media;
    public boolean force_small_media;
    public kyb game;
    public lyb geo;
    public int heading;
    public int id;
    public String last_name;
    public boolean live_photo;
    public boolean manual;
    public boolean nopremium;
    public bnc peer;
    public int period;
    public String phone_number;
    public TLRPC.Photo photo;
    public String provider;
    public int proximity_notification_radius;
    public int receipt_msg_id;
    public boolean round;
    public boolean safe;
    public boolean shipping_address_requested;
    public boolean spoiler;
    public long stars_amount;
    public String start_param;
    public e0d storyItem;
    public boolean test;
    public String title;
    public long total_amount;
    public int ttl_seconds;
    public long user_id;
    public String vcard;
    public String venue_id;
    public String venue_type;
    public boolean via_mention;
    public boolean video;
    public TLRPC.Photo video_cover;
    public int video_timestamp;
    public boolean voice;
    public tcd webpage;
    public ArrayList<TLRPC.Document> alt_documents = new ArrayList<>();
    public ArrayList<gfc> extended_media = new ArrayList<>();

    public static mfc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        mfc tL_messageMediaInvoice_layer145;
        switch (i) {
            case TLRPC.TL_messageMediaInvoice_layer145.constructor /* -2074799289 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaInvoice_layer145();
                break;
            case -1974226924:
                tL_messageMediaInvoice_layer145 = new kgc();
                break;
            case -1666158377:
                tL_messageMediaInvoice_layer145 = new sfc();
                tL_messageMediaInvoice_layer145.document = new TLRPC.TL_documentEmpty();
                break;
            case lgc.constructor /* -1618676578 */:
                tL_messageMediaInvoice_layer145 = new lgc();
                break;
            case TLRPC.TL_messageMediaVideo_old.constructor /* -1563278704 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaVideo_old();
                break;
            case -1557277184:
                tL_messageMediaInvoice_layer145 = new pgc();
                break;
            case TLRPC.TL_messageMediaWidget_layer233.constructor /* -1473134793 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaWidget_layer233();
                break;
            case -1467669359:
                tL_messageMediaInvoice_layer145 = new egc();
                break;
            case -1442366485:
                tL_messageMediaInvoice_layer145 = new agc();
                break;
            case TLRPC.TL_messageMediaPhoto_layer74.constructor /* -1256047857 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaPhoto_layer74();
                break;
            case TLRPC.TL_messageMediaWidget_old.constructor /* -1209173235 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaWidget_old();
                break;
            case -1186937242:
                tL_messageMediaInvoice_layer145 = new yfc();
                break;
            case -963047320:
                tL_messageMediaInvoice_layer145 = new cgc();
                break;
            case TLRPC.TL_messageMediaAudio_layer45.constructor /* -961117440 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaAudio_layer45();
                break;
            case -946147811:
                tL_messageMediaInvoice_layer145 = new p77((byte) 0);
                break;
            case -946147809:
                tL_messageMediaInvoice_layer145 = new p77((byte) 1);
                break;
            case TLRPC.TL_messageMediaPhoto_old.constructor /* -926655958 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaPhoto_old();
                break;
            case -899896439:
                tL_messageMediaInvoice_layer145 = new ngc();
                break;
            case TLRPC.TL_messageMediaStory_layer162.constructor /* -877523576 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaStory_layer162();
                break;
            case -873313984:
                tL_messageMediaInvoice_layer145 = new ofc((byte) 0);
                break;
            case -827703647:
                tL_messageMediaInvoice_layer145 = new bgc();
                break;
            case -626162256:
                tL_messageMediaInvoice_layer145 = new dgc((byte) 1);
                break;
            case TLRPC.TL_messageMediaDocument_layer197_2.constructor /* -608307692 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaDocument_layer197_2();
                break;
            case -581497899:
                tL_messageMediaInvoice_layer145 = new ufc();
                break;
            case -571405253:
                tL_messageMediaInvoice_layer145 = new ogc();
                break;
            case fgc.constructor /* -501814429 */:
                tL_messageMediaInvoice_layer145 = new fgc();
                break;
            case TLRPC.TL_messageMediaDocument_layer68.constructor /* -203411800 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaDocument_layer68();
                break;
            case TLRPC.TL_messageMediaInvoice.constructor /* -156940077 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaInvoice();
                break;
            case -38694904:
                tL_messageMediaInvoice_layer145 = new wfc();
                break;
            case 147581959:
                tL_messageMediaInvoice_layer145 = new pfc();
                break;
            case qgc.constructor /* 574157332 */:
                tL_messageMediaInvoice_layer145 = new qgc();
                break;
            case TLRPC.TL_messageMediaUnsupported_old.constructor /* 694364726 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaUnsupported_old();
                break;
            case 784356159:
                tL_messageMediaInvoice_layer145 = new mgc();
                break;
            case TLRPC.TL_messageMediaDocument_old.constructor /* 802824708 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaDocument_old();
                break;
            case TLRPC.TL_messageMediaPhoto_layer68.constructor /* 1032643901 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaPhoto_layer68();
                break;
            case 1038967584:
                tL_messageMediaInvoice_layer145 = new vfc();
                break;
            case 1065280907:
                tL_messageMediaInvoice_layer145 = new qfc((byte) 1);
                break;
            case 1272375192:
                tL_messageMediaInvoice_layer145 = new igc();
                break;
            case 1291114285:
                tL_messageMediaInvoice_layer145 = new tfc();
                break;
            case rfc.constructor /* 1389939929 */:
                tL_messageMediaInvoice_layer145 = new rfc();
                break;
            case 1457575028:
                tL_messageMediaInvoice_layer145 = new xfc();
                break;
            case 1478887012:
                tL_messageMediaInvoice_layer145 = new dgc((byte) 0);
                break;
            case TLRPC.TL_messageMediaVideo_layer45.constructor /* 1540298357 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaVideo_layer45();
                break;
            case 1585262393:
                tL_messageMediaInvoice_layer145 = new ofc((byte) 1);
                break;
            case 1670374507:
                tL_messageMediaInvoice_layer145 = new qfc((byte) 0);
                break;
            case 1758159491:
                tL_messageMediaInvoice_layer145 = new jgc();
                break;
            case 1766936791:
                tL_messageMediaInvoice_layer145 = new ggc();
                break;
            case 1882335561:
                tL_messageMediaInvoice_layer145 = new nfc();
                break;
            case 2000637542:
                tL_messageMediaInvoice_layer145 = new hgc();
                break;
            case TLRPC.TL_messageMediaVenue_layer71.constructor /* 2031269663 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaVenue_layer71();
                break;
            case 2084316681:
                tL_messageMediaInvoice_layer145 = new zfc();
                break;
            case TLRPC.TL_messageMediaDocument_layer74.constructor /* 2084836563 */:
                tL_messageMediaInvoice_layer145 = new TLRPC.TL_messageMediaDocument_layer74();
                break;
            default:
                tL_messageMediaInvoice_layer145 = null;
                break;
        }
        return (mfc) TLObject.TLdeserialize("MessageMedia", tL_messageMediaInvoice_layer145, inputSerializedData, i, z);
    }
}
