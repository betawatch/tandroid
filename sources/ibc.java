// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ibc extends TLObject {
    public String address;
    public long amount;
    public h4c call;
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
    public xic reason;
    public boolean recurring_init;
    public int score;
    public int subscription_until_date;
    public String title;
    public long total_amount;
    public int ttl;
    public long user_id;
    public ArrayList<Long> users = new ArrayList<>();
    public boolean video;
    public s1d wallpaper;

    public static ibc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2132731265:
                tLObject = new odc();
                break;
            case -2068281992:
                tLObject = new gdc();
                break;
            case -2015170219:
                tLObject = new scc();
                break;
            case -1892568281:
                tLObject = new mdc();
                break;
            case -1834538890:
                tLObject = new kcc();
                break;
            case -1825969613:
                tLObject = new vcc();
                break;
            case -1799538451:
                tLObject = new pdc();
                break;
            case -1787656893:
                tLObject = new kec();
                break;
            case -1781355374:
                tLObject = new obc();
                break;
            case -1780625559:
                tLObject = new vec();
                break;
            case -1780220945:
                tLObject = new vbc();
                break;
            case -1776926890:
                tLObject = new ndc((byte) 1);
                break;
            case -1730095465:
                tLObject = new lcc();
                break;
            case -1682706620:
                tLObject = new mec();
                break;
            case -1650340500:
                tLObject = new qdc();
                break;
            case -1615153660:
                tLObject = new ycc();
                break;
            case -1539362612:
                tLObject = new wbc();
                break;
            case -1503425638:
                tLObject = new ubc();
                break;
            case -1475391004:
                tLObject = new qcc();
                break;
            case -1465661799:
                tLObject = new pcc();
                break;
            case -1441072131:
                tLObject = new bec();
                break;
            case -1434950843:
                tLObject = new xdc();
                break;
            case TLRPC.TL_messageActionBotAllowed_layer153.constructor /* -1410748418 */:
                tLObject = new TLRPC.TL_messageActionBotAllowed_layer153();
                break;
            case -1407246387:
                tLObject = new idc();
                break;
            case -1394619519:
                tLObject = new iec();
                break;
            case -1341372510:
                tLObject = new sdc();
                break;
            case -1336546578:
                tLObject = new qbc();
                break;
            case -1333866363:
                tLObject = new cdc();
                break;
            case -1316338916:
                tLObject = new afc();
                break;
            case -1297179892:
                tLObject = new xbc();
                break;
            case -1281329567:
                tLObject = new xcc();
                break;
            case -1262252875:
                tLObject = new cfc();
                break;
            case -1247687078:
                tLObject = new zbc();
                break;
            case -1230047312:
                tLObject = new jcc();
                break;
            case -1189364422:
                tLObject = new wdc();
                break;
            case -1136350937:
                tLObject = new zdc();
                break;
            case -1126755303:
                tLObject = new hdc();
                break;
            case -1119368275:
                tLObject = new tbc();
                break;
            case -1082301070:
                tLObject = new edc();
                break;
            case TLRPC.TL_messageActionSetSameChatWallPaper.constructor /* -1065845395 */:
                tLObject = new TLRPC.TL_messageActionSetSameChatWallPaper();
                break;
            case -1064024032:
                tLObject = new zec();
                break;
            case -1043140154:
                tLObject = new fdc();
                break;
            case kbc.constructor /* -988359047 */:
                tLObject = new kbc();
                break;
            case -970673810:
                tLObject = new kdc();
                break;
            case -940721021:
                wec wecVar = new wec();
                wecVar.list = new ArrayList<>();
                tLObject = wecVar;
                break;
            case TLRPC.TL_messageActionGiftPremium_layer189.constructor /* -935499028 */:
                tLObject = new TLRPC.TL_messageActionGiftPremium_layer189();
                break;
            case -872240531:
                tLObject = new jbc();
                break;
            case -864265079:
                xec xecVar = new xec();
                xecVar.completed = new ArrayList<>();
                xecVar.incompleted = new ArrayList<>();
                tLObject = xecVar;
                break;
            case TLRPC.TL_messageActionGiftCode_layer167.constructor /* -758129906 */:
                tLObject = new TLRPC.TL_messageActionGiftCode_layer167();
                break;
            case -655036249:
                tLObject = new oec();
                break;
            case -648257196:
                vdc vdcVar = new vdc();
                vdcVar.types = new ArrayList<>();
                tLObject = vdcVar;
                break;
            case -614898352:
                tLObject = new qec();
                break;
            case -519864430:
                tLObject = new ecc();
                break;
            case -511160261:
                tLObject = new nbc();
                break;
            case -452349573:
                tLObject = new lbc();
                break;
            case -423422686:
                tLObject = new lec();
                break;
            case TLRPC.TL_messageActionAttachMenuBotAllowed.constructor /* -404267113 */:
                tLObject = new TLRPC.TL_messageActionAttachMenuBotAllowed();
                break;
            case cec.constructor /* -366202413 */:
                tLObject = new cec();
                break;
            case -365344535:
                tLObject = new pbc();
                break;
            case -339958837:
                tLObject = new ccc();
                break;
            case -293988970:
                tLObject = new tec();
                break;
            case -229775366:
                tLObject = new pec();
                break;
            case -202219658:
                tLObject = new hcc();
                break;
            case -123931160:
                tLObject = new bcc();
                break;
            case -85549226:
                tLObject = new icc();
                break;
            case TLRPC.TL_messageActionRequestedPeer_layer168.constructor /* -25742243 */:
                tLObject = new TLRPC.TL_messageActionRequestedPeer_layer168();
                break;
            case -6288180:
                tLObject = new ldc();
                break;
            case TLRPC.TL_messageActionPhoneNumberRequest.constructor /* 29007925 */:
                tLObject = new TLRPC.TL_messageActionPhoneNumberRequest();
                break;
            case 51520707:
                tLObject = new acc();
                break;
            case 139818551:
                tLObject = new nec();
                break;
            case 228168278:
                tLObject = new yec();
                break;
            case rbc.constructor /* 365886720 */:
                tLObject = new rbc();
                break;
            case 375414334:
                tLObject = new bdc();
                break;
            case 638024601:
                tLObject = new hec();
                break;
            case 715107781:
                tLObject = new tcc();
                break;
            case 747579941:
                tLObject = new rec();
                break;
            case TLRPC.TL_messageActionStarGiftUnique_layer210.constructor /* 775611918 */:
                tLObject = new TLRPC.TL_messageActionStarGiftUnique_layer210();
                break;
            case 805187450:
                gcc gccVar = new gcc();
                gccVar.other_participants = new ArrayList<>();
                tLObject = gccVar;
                break;
            case tdc.constructor /* 827428507 */:
                tLObject = new tdc();
                break;
            case mcc.constructor /* 834962247 */:
                tLObject = new mcc();
                break;
            case 858499565:
                tLObject = new rcc();
                break;
            case 888627955:
                tLObject = new jec();
                break;
            case 888697961:
                tLObject = new ucc();
                break;
            case 966161628:
                tLObject = new rdc();
                break;
            case 1007897979:
                tLObject = new aec();
                break;
            case 1042781114:
                tLObject = new ddc();
                break;
            case 1080663248:
                tLObject = new ndc((byte) 0);
                break;
            case 1102307842:
                tLObject = new jdc();
                break;
            case 1145726312:
                tLObject = new dec();
                break;
            case 1171632161:
                tLObject = new occ();
                break;
            case TLRPC.TL_messageActionStarGift_layer211.constructor /* 1192749220 */:
                tLObject = new TLRPC.TL_messageActionStarGift_layer211();
                break;
            case 1200788123:
                tLObject = new udc();
                break;
            case 1205698681:
                tLObject = new dfc();
                break;
            case 1217033015:
                tLObject = new sbc();
                break;
            case ncc.constructor /* 1223234306 */:
                tLObject = new ncc();
                break;
            case 1250688640:
                tLObject = new dcc();
                break;
            case 1345295095:
                tLObject = new zcc();
                break;
            case 1348510708:
                tLObject = new ydc();
                break;
            case 1371385889:
                tLObject = new fcc();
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
                tLObject = new sec();
                break;
            case 1562426088:
                tLObject = new mbc();
                break;
            case TLRPC.TL_messageActionChatAddUser_old.constructor /* 1581055051 */:
                tLObject = new TLRPC.TL_messageActionChatAddUser_old();
                break;
            case TLRPC.TL_messageActionGiftCode_layer189.constructor /* 1737240073 */:
                tLObject = new TLRPC.TL_messageActionGiftCode_layer189();
                break;
            case 1773716671:
                tLObject = new bfc();
                break;
            case 1777932024:
                tLObject = new uec();
                break;
            case TLRPC.TL_messageActionGiftPremium_layer216.constructor /* 1818391802 */:
                tLObject = new TLRPC.TL_messageActionGiftPremium_layer216();
                break;
            case 1940760427:
                tLObject = new fec();
                break;
            case 1991897370:
                tLObject = new adc();
                break;
            case 2000845012:
                tLObject = new eec();
                break;
            case 2047704898:
                tLObject = new wcc();
                break;
            case gec.constructor /* 2115768711 */:
                tLObject = new gec();
                break;
            case 2144015272:
                tLObject = new ybc();
                break;
            default:
                tLObject = null;
                break;
        }
        return (ibc) TLObject.TLdeserialize("MessageAction", tLObject, inputSerializedData, i, z);
    }
}
