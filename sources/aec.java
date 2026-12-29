// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class aec extends TLObject {
    public String address;
    public long amount;
    public y6c call;
    public long channel_id;
    public long chat_id;
    public long cryptoAmount;
    public String cryptoCurrency;
    public String currency;
    public int days;
    public int duration;
    public TLRPC.DecryptedMessageAction encryptedAction;
    public int flags;
    public TLRPC.UserProfilePhoto newUserPhoto;
    public TLRPC.Photo photo;
    public plc reason;
    public boolean recurring_init;
    public int score;
    public int subscription_until_date;
    public String title;
    public long total_amount;
    public int ttl;
    public long user_id;
    public ArrayList<Long> users = new ArrayList<>();
    public boolean video;
    public m4d wallpaper;

    public static aec TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2132731265:
                tLObject = new ggc();
                break;
            case -2068281992:
                tLObject = new yfc();
                break;
            case -2015170219:
                tLObject = new kfc();
                break;
            case -1892568281:
                tLObject = new egc();
                break;
            case -1834538890:
                tLObject = new cfc();
                break;
            case -1825969613:
                tLObject = new nfc();
                break;
            case -1799538451:
                tLObject = new hgc();
                break;
            case -1787656893:
                tLObject = new chc();
                break;
            case -1781355374:
                tLObject = new gec();
                break;
            case -1780625559:
                tLObject = new nhc();
                break;
            case -1780220945:
                tLObject = new nec();
                break;
            case -1776926890:
                tLObject = new fgc((byte) 1);
                break;
            case -1730095465:
                tLObject = new dfc();
                break;
            case -1682706620:
                tLObject = new ehc();
                break;
            case -1650340500:
                tLObject = new igc();
                break;
            case -1615153660:
                tLObject = new qfc();
                break;
            case -1539362612:
                tLObject = new oec();
                break;
            case -1503425638:
                tLObject = new mec();
                break;
            case -1475391004:
                tLObject = new ifc();
                break;
            case -1465661799:
                tLObject = new hfc();
                break;
            case -1441072131:
                tLObject = new tgc();
                break;
            case -1434950843:
                tLObject = new pgc();
                break;
            case TLRPC.TL_messageActionBotAllowed_layer153.constructor /* -1410748418 */:
                tLObject = new TLRPC.TL_messageActionBotAllowed_layer153();
                break;
            case -1407246387:
                tLObject = new agc();
                break;
            case -1394619519:
                tLObject = new ahc();
                break;
            case -1341372510:
                tLObject = new kgc();
                break;
            case -1336546578:
                tLObject = new iec();
                break;
            case -1333866363:
                tLObject = new ufc();
                break;
            case -1316338916:
                tLObject = new shc();
                break;
            case -1297179892:
                tLObject = new pec();
                break;
            case -1281329567:
                tLObject = new pfc();
                break;
            case -1262252875:
                tLObject = new uhc();
                break;
            case -1247687078:
                tLObject = new rec();
                break;
            case -1230047312:
                tLObject = new bfc();
                break;
            case -1189364422:
                tLObject = new ogc();
                break;
            case -1136350937:
                tLObject = new rgc();
                break;
            case -1126755303:
                tLObject = new zfc();
                break;
            case -1119368275:
                tLObject = new lec();
                break;
            case -1082301070:
                tLObject = new wfc();
                break;
            case TLRPC.TL_messageActionSetSameChatWallPaper.constructor /* -1065845395 */:
                tLObject = new TLRPC.TL_messageActionSetSameChatWallPaper();
                break;
            case -1064024032:
                tLObject = new rhc();
                break;
            case -1043140154:
                tLObject = new xfc();
                break;
            case cec.constructor /* -988359047 */:
                tLObject = new cec();
                break;
            case -970673810:
                tLObject = new cgc();
                break;
            case -940721021:
                ohc ohcVar = new ohc();
                ohcVar.list = new ArrayList<>();
                tLObject = ohcVar;
                break;
            case TLRPC.TL_messageActionGiftPremium_layer189.constructor /* -935499028 */:
                tLObject = new TLRPC.TL_messageActionGiftPremium_layer189();
                break;
            case -872240531:
                tLObject = new bec();
                break;
            case -864265079:
                phc phcVar = new phc();
                phcVar.completed = new ArrayList<>();
                phcVar.incompleted = new ArrayList<>();
                tLObject = phcVar;
                break;
            case TLRPC.TL_messageActionGiftCode_layer167.constructor /* -758129906 */:
                tLObject = new TLRPC.TL_messageActionGiftCode_layer167();
                break;
            case -655036249:
                tLObject = new ghc();
                break;
            case -648257196:
                ngc ngcVar = new ngc();
                ngcVar.types = new ArrayList<>();
                tLObject = ngcVar;
                break;
            case -614898352:
                tLObject = new ihc();
                break;
            case -519864430:
                tLObject = new wec();
                break;
            case -511160261:
                tLObject = new fec();
                break;
            case -452349573:
                tLObject = new dec();
                break;
            case -423422686:
                tLObject = new dhc();
                break;
            case TLRPC.TL_messageActionAttachMenuBotAllowed.constructor /* -404267113 */:
                tLObject = new TLRPC.TL_messageActionAttachMenuBotAllowed();
                break;
            case ugc.constructor /* -366202413 */:
                tLObject = new ugc();
                break;
            case -365344535:
                tLObject = new hec();
                break;
            case -339958837:
                tLObject = new uec();
                break;
            case -293988970:
                tLObject = new lhc();
                break;
            case -229775366:
                tLObject = new hhc();
                break;
            case -202219658:
                tLObject = new zec();
                break;
            case -123931160:
                tLObject = new tec();
                break;
            case -85549226:
                tLObject = new afc();
                break;
            case TLRPC.TL_messageActionRequestedPeer_layer168.constructor /* -25742243 */:
                tLObject = new TLRPC.TL_messageActionRequestedPeer_layer168();
                break;
            case -6288180:
                tLObject = new dgc();
                break;
            case TLRPC.TL_messageActionPhoneNumberRequest.constructor /* 29007925 */:
                tLObject = new TLRPC.TL_messageActionPhoneNumberRequest();
                break;
            case 51520707:
                tLObject = new sec();
                break;
            case 139818551:
                tLObject = new fhc();
                break;
            case 228168278:
                tLObject = new qhc();
                break;
            case jec.constructor /* 365886720 */:
                tLObject = new jec();
                break;
            case 375414334:
                tLObject = new tfc();
                break;
            case 638024601:
                tLObject = new zgc();
                break;
            case 715107781:
                tLObject = new lfc();
                break;
            case 747579941:
                tLObject = new jhc();
                break;
            case TLRPC.TL_messageActionStarGiftUnique_layer210.constructor /* 775611918 */:
                tLObject = new TLRPC.TL_messageActionStarGiftUnique_layer210();
                break;
            case 805187450:
                yec yecVar = new yec();
                yecVar.other_participants = new ArrayList<>();
                tLObject = yecVar;
                break;
            case lgc.constructor /* 827428507 */:
                tLObject = new lgc();
                break;
            case efc.constructor /* 834962247 */:
                tLObject = new efc();
                break;
            case 858499565:
                tLObject = new jfc();
                break;
            case 888627955:
                tLObject = new bhc();
                break;
            case 888697961:
                tLObject = new mfc();
                break;
            case 966161628:
                tLObject = new jgc();
                break;
            case 1007897979:
                tLObject = new sgc();
                break;
            case 1042781114:
                tLObject = new vfc();
                break;
            case 1080663248:
                tLObject = new fgc((byte) 0);
                break;
            case 1102307842:
                tLObject = new bgc();
                break;
            case 1145726312:
                tLObject = new vgc();
                break;
            case 1171632161:
                tLObject = new gfc();
                break;
            case TLRPC.TL_messageActionStarGift_layer211.constructor /* 1192749220 */:
                tLObject = new TLRPC.TL_messageActionStarGift_layer211();
                break;
            case 1200788123:
                tLObject = new mgc();
                break;
            case 1205698681:
                tLObject = new vhc();
                break;
            case 1217033015:
                tLObject = new kec();
                break;
            case ffc.constructor /* 1223234306 */:
                tLObject = new ffc();
                break;
            case 1250688640:
                tLObject = new vec();
                break;
            case 1345295095:
                tLObject = new rfc();
                break;
            case 1348510708:
                tLObject = new qgc();
                break;
            case 1371385889:
                tLObject = new xec();
                break;
            case TLRPC.TL_messageActionUserJoined.constructor /* 1431655760 */:
                tLObject = new TLRPC.TL_messageActionUserJoined();
                break;
            case TLRPC.TL_messageActionUserUpdatedPhoto.constructor /* 1431655761 */:
                tLObject = new TLRPC.TL_messageActionUserUpdatedPhoto();
                break;
            case TLRPC.TL_messageActionTTLChange.constructor /* 1431655762 */:
                tLObject = new TLRPC.TL_messageActionTTLChange();
                break;
            case TLRPC.TL_messageActionCreatedBroadcastList.constructor /* 1431655767 */:
                tLObject = new TLRPC.TL_messageActionCreatedBroadcastList();
                break;
            case TLRPC.TL_messageActionLoginUnknownLocation.constructor /* 1431655925 */:
                tLObject = new TLRPC.TL_messageActionLoginUnknownLocation();
                break;
            case TLRPC.TL_messageEncryptedAction.constructor /* 1431655927 */:
                tLObject = new TLRPC.TL_messageEncryptedAction();
                break;
            case TLRPC.TL_messageActionGiftCode_layer216.constructor /* 1456486804 */:
                tLObject = new TLRPC.TL_messageActionGiftCode_layer216();
                break;
            case 1474192222:
                tLObject = new khc();
                break;
            case 1562426088:
                tLObject = new eec();
                break;
            case TLRPC.TL_messageActionChatAddUser_old.constructor /* 1581055051 */:
                tLObject = new TLRPC.TL_messageActionChatAddUser_old();
                break;
            case TLRPC.TL_messageActionGiftCode_layer189.constructor /* 1737240073 */:
                tLObject = new TLRPC.TL_messageActionGiftCode_layer189();
                break;
            case 1773716671:
                tLObject = new thc();
                break;
            case 1777932024:
                tLObject = new mhc();
                break;
            case TLRPC.TL_messageActionGiftPremium_layer216.constructor /* 1818391802 */:
                tLObject = new TLRPC.TL_messageActionGiftPremium_layer216();
                break;
            case 1940760427:
                tLObject = new xgc();
                break;
            case 1991897370:
                tLObject = new sfc();
                break;
            case 2000845012:
                tLObject = new wgc();
                break;
            case 2047704898:
                tLObject = new ofc();
                break;
            case ygc.constructor /* 2115768711 */:
                tLObject = new ygc();
                break;
            case 2144015272:
                tLObject = new qec();
                break;
            default:
                tLObject = null;
                break;
        }
        return (aec) TLObject.TLdeserialize("MessageAction", tLObject, inputSerializedData, i, z);
    }
}
