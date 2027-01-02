// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class fec extends TLObject {
    public String address;
    public String attachPath;
    public byte[] bytes;
    public String captionLegacy;
    public String currency;
    public String description;
    public dsb document;
    public String first_name;
    public int flags;
    public boolean force_large_media;
    public boolean force_small_media;
    public cwb game;
    public dwb geo;
    public int heading;
    public int id;
    public String last_name;
    public boolean live_photo;
    public boolean manual;
    public boolean nopremium;
    public ylc peer;
    public int period;
    public String phone_number;
    public TLRPC.Photo photo;
    public String provider;
    public int proximity_notification_radius;
    public int receipt_msg_id;
    public boolean round;
    public boolean safe;
    public boolean spoiler;
    public i0d storyItem;
    public boolean test;
    public String title;
    public long total_amount;
    public int ttl_seconds;
    public long user_id;
    public String vcard;
    public String venue_id;
    public String venue_type;
    public boolean via_mention;
    public TLRPC.Photo video_cover;
    public int video_timestamp;
    public boolean voice;
    public xcd webpage;
    public ArrayList<dsb> alt_documents = new ArrayList<>();
    public ArrayList<zdc> extended_media = new ArrayList<>();

    public static fec TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject xecVar;
        switch (i) {
            case -2074799289:
                xecVar = new xec();
                break;
            case -1974226924:
                xecVar = new efc();
                break;
            case -1666158377:
                xecVar = new lec((byte) 0);
                break;
            case ffc.constructor /* -1618676578 */:
                xecVar = new ffc();
                break;
            case TLRPC.TL_messageMediaVideo_old.constructor /* -1563278704 */:
                xecVar = new TLRPC.TL_messageMediaVideo_old();
                break;
            case -1557277184:
                xecVar = new jfc();
                break;
            case -1467669359:
                xecVar = new yec();
                break;
            case -1442366485:
                xecVar = new sec();
                break;
            case TLRPC.TL_messageMediaPhoto_layer74.constructor /* -1256047857 */:
                xecVar = new TLRPC.TL_messageMediaPhoto_layer74();
                break;
            case -1186937242:
                xecVar = new qec();
                break;
            case -963047320:
                xecVar = new uec();
                break;
            case TLRPC.TL_messageMediaAudio_layer45.constructor /* -961117440 */:
                xecVar = new TLRPC.TL_messageMediaAudio_layer45();
                break;
            case -946147811:
                xecVar = new d57((byte) 0);
                break;
            case -946147809:
                xecVar = new d57((byte) 1);
                break;
            case TLRPC.TL_messageMediaPhoto_old.constructor /* -926655958 */:
                xecVar = new TLRPC.TL_messageMediaPhoto_old();
                break;
            case -899896439:
                xecVar = new hfc();
                break;
            case TLRPC.TL_messageMediaStory_layer162.constructor /* -877523576 */:
                xecVar = new TLRPC.TL_messageMediaStory_layer162();
                break;
            case -873313984:
                xecVar = new hec((byte) 0);
                break;
            case -827703647:
                xecVar = new tec();
                break;
            case -626162256:
                xecVar = new vec((byte) 1);
                break;
            case -581497899:
                xecVar = new mec();
                break;
            case -571405253:
                xecVar = new ifc();
                break;
            case zec.constructor /* -501814429 */:
                xecVar = new zec();
                break;
            case TLRPC.TL_messageMediaDocument_layer68.constructor /* -203411800 */:
                xecVar = new TLRPC.TL_messageMediaDocument_layer68();
                break;
            case -156940077:
                xecVar = new wec();
                break;
            case -38694904:
                xecVar = new oec();
                break;
            case 147581959:
                xecVar = new iec();
                break;
            case 574157332:
                xecVar = new kfc();
                break;
            case TLRPC.TL_messageMediaUnsupported_old.constructor /* 694364726 */:
                xecVar = new TLRPC.TL_messageMediaUnsupported_old();
                break;
            case 784356159:
                xecVar = new gfc();
                break;
            case TLRPC.TL_messageMediaDocument_old.constructor /* 802824708 */:
                xecVar = new TLRPC.TL_messageMediaDocument_old();
                break;
            case TLRPC.TL_messageMediaPhoto_layer68.constructor /* 1032643901 */:
                xecVar = new TLRPC.TL_messageMediaPhoto_layer68();
                break;
            case 1038967584:
                xecVar = new nec();
                break;
            case 1065280907:
                xecVar = new jec((byte) 1);
                break;
            case 1272375192:
                xecVar = new cfc();
                break;
            case 1291114285:
                xecVar = new lec((byte) 1);
                break;
            case kec.constructor /* 1389939929 */:
                xecVar = new kec();
                break;
            case 1457575028:
                xecVar = new pec();
                break;
            case 1478887012:
                xecVar = new vec((byte) 0);
                break;
            case TLRPC.TL_messageMediaVideo_layer45.constructor /* 1540298357 */:
                xecVar = new TLRPC.TL_messageMediaVideo_layer45();
                break;
            case 1585262393:
                xecVar = new hec((byte) 1);
                break;
            case 1670374507:
                xecVar = new jec((byte) 0);
                break;
            case 1758159491:
                xecVar = new dfc();
                break;
            case 1766936791:
                xecVar = new afc();
                break;
            case 1882335561:
                xecVar = new gec();
                break;
            case 2000637542:
                xecVar = new bfc();
                break;
            case TLRPC.TL_messageMediaVenue_layer71.constructor /* 2031269663 */:
                xecVar = new TLRPC.TL_messageMediaVenue_layer71();
                break;
            case 2084316681:
                xecVar = new rec();
                break;
            case TLRPC.TL_messageMediaDocument_layer74.constructor /* 2084836563 */:
                xecVar = new TLRPC.TL_messageMediaDocument_layer74();
                break;
            default:
                xecVar = null;
                break;
        }
        return (fec) TLObject.TLdeserialize("MessageMedia", xecVar, inputSerializedData, i, z);
    }
}
