// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class gac extends TLObject {
    public String address;
    public long amount;
    public c2c call;
    public long channel_id;
    public long chat_id;
    public long cryptoAmount;
    public String cryptoCurrency;
    public String currency;
    public int days;
    public int duration;
    public TLRPC.DecryptedMessageAction encryptedAction;
    public int flags;
    public q9d newUserPhoto;
    public TLRPC.Photo photo;
    public aoc reason;
    public boolean recurring_init;
    public int score;
    public int subscription_until_date;
    public String title;
    public long total_amount;
    public int ttl;
    public long user_id;
    public ArrayList<Long> users = new ArrayList<>();
    public boolean video;
    public ibd wallpaper;

    public static gac TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        gac gacVar;
        switch (i) {
            case -2132731265:
                gacVar = new rcc();
                break;
            case -2068281992:
                gacVar = new jcc();
                break;
            case -2015170219:
                gacVar = new vbc();
                break;
            case -1892568281:
                gacVar = new pcc();
                break;
            case -1834538890:
                gacVar = new kbc();
                break;
            case -1825969613:
                gacVar = new ybc();
                break;
            case -1799538451:
                gacVar = new scc();
                break;
            case -1787656893:
                gacVar = new mdc((byte) 4);
                break;
            case -1781355374:
                gacVar = new oac();
                break;
            case -1780625559:
                gacVar = new wdc();
                break;
            case -1780220945:
                gacVar = new vac();
                break;
            case -1776926890:
                gacVar = new qcc((byte) 1);
                break;
            case -1730095465:
                gacVar = new lbc();
                break;
            case -1682706620:
                gacVar = new ndc();
                break;
            case -1650340500:
                gacVar = new tcc();
                break;
            case -1615153660:
                gacVar = new bcc();
                break;
            case -1539362612:
                gacVar = new wac();
                break;
            case -1503425638:
                gacVar = new uac();
                break;
            case -1475391004:
                gacVar = new tbc();
                break;
            case -1465661799:
                gacVar = new sbc();
                break;
            case -1441072131:
                gacVar = new fdc();
                break;
            case -1434950843:
                gacVar = new bdc();
                break;
            case -1410748418:
                gacVar = new kac();
                break;
            case -1407246387:
                gacVar = new lcc();
                break;
            case -1394619519:
                gacVar = new mdc((byte) 1);
                break;
            case -1341372510:
                gacVar = new vcc();
                break;
            case -1336546578:
                gacVar = new qac();
                break;
            case -1333866363:
                gacVar = new fcc();
                break;
            case -1316338916:
                gacVar = new bec();
                break;
            case -1297179892:
                gacVar = new xac();
                break;
            case -1281329567:
                gacVar = new acc();
                break;
            case -1262252875:
                gacVar = new dec();
                break;
            case -1247687078:
                gacVar = new zac();
                break;
            case -1230047312:
                gacVar = new jbc();
                break;
            case -1189364422:
                gacVar = new adc();
                break;
            case -1136350937:
                gacVar = new ddc();
                break;
            case -1126755303:
                gacVar = new kcc();
                break;
            case -1119368275:
                gacVar = new tac();
                break;
            case -1082301070:
                gacVar = new hcc();
                break;
            case -1065845395:
                gacVar = new gdc();
                break;
            case -1064024032:
                gacVar = new aec();
                break;
            case -1043140154:
                gacVar = new icc();
                break;
            case -988359047:
                gacVar = new jac();
                break;
            case -970673810:
                gacVar = new ncc();
                break;
            case -940721021:
                xdc xdcVar = new xdc();
                xdcVar.list = new ArrayList<>();
                gacVar = xdcVar;
                break;
            case -935499028:
                gacVar = new pbc();
                break;
            case -872240531:
                gacVar = new iac();
                break;
            case -864265079:
                ydc ydcVar = new ydc();
                ydcVar.completed = new ArrayList<>();
                ydcVar.incompleted = new ArrayList<>();
                gacVar = ydcVar;
                break;
            case TLRPC.TL_messageActionGiftCode_layer167.constructor /* -758129906 */:
                gacVar = new TLRPC.TL_messageActionGiftCode_layer167();
                break;
            case -655036249:
                gacVar = new pdc();
                break;
            case -648257196:
                zcc zccVar = new zcc();
                zccVar.types = new ArrayList<>();
                gacVar = zccVar;
                break;
            case -614898352:
                gacVar = new rdc();
                break;
            case -519864430:
                gacVar = new ebc();
                break;
            case -511160261:
                gacVar = new nac();
                break;
            case -452349573:
                gacVar = new lac();
                break;
            case -423422686:
                gacVar = new mdc((byte) 5);
                break;
            case -404267113:
                gacVar = new hac();
                break;
            case hdc.constructor /* -366202413 */:
                gacVar = new hdc();
                break;
            case -365344535:
                gacVar = new pac();
                break;
            case -339958837:
                gacVar = new cbc();
                break;
            case -293988970:
                gacVar = new udc();
                break;
            case -229775366:
                gacVar = new qdc();
                break;
            case -202219658:
                gacVar = new hbc();
                break;
            case -123931160:
                gacVar = new bbc();
                break;
            case -85549226:
                gacVar = new ibc();
                break;
            case -25742243:
                gacVar = new xcc();
                break;
            case -6288180:
                gacVar = new occ();
                break;
            case TLRPC.TL_messageActionPhoneNumberRequest.constructor /* 29007925 */:
                gacVar = new TLRPC.TL_messageActionPhoneNumberRequest();
                break;
            case 51520707:
                gacVar = new abc();
                break;
            case 139818551:
                gacVar = new odc();
                break;
            case 228168278:
                gacVar = new zdc();
                break;
            case 365886720:
                gacVar = new rac();
                break;
            case 375414334:
                gacVar = new ecc();
                break;
            case 638024601:
                gacVar = new mdc((byte) 0);
                break;
            case 715107781:
                gacVar = new wbc();
                break;
            case 747579941:
                gacVar = new sdc();
                break;
            case 775611918:
                gacVar = new mdc((byte) 2);
                break;
            case 805187450:
                gbc gbcVar = new gbc();
                gbcVar.other_participants = new ArrayList<>();
                gacVar = gbcVar;
                break;
            case 827428507:
                gacVar = new wcc();
                break;
            case mbc.constructor /* 834962247 */:
                gacVar = new mbc();
                break;
            case 858499565:
                gacVar = new ubc();
                break;
            case 888627955:
                gacVar = new mdc((byte) 3);
                break;
            case 888697961:
                gacVar = new xbc();
                break;
            case 966161628:
                gacVar = new ucc();
                break;
            case 1007897979:
                gacVar = new edc();
                break;
            case 1042781114:
                gacVar = new gcc();
                break;
            case 1080663248:
                gacVar = new qcc((byte) 0);
                break;
            case 1102307842:
                gacVar = new mcc();
                break;
            case 1145726312:
                gacVar = new idc();
                break;
            case 1171632161:
                gacVar = new rbc();
                break;
            case TLRPC.TL_messageActionStarGift_layer211.constructor /* 1192749220 */:
                gacVar = new TLRPC.TL_messageActionStarGift_layer211();
                break;
            case 1200788123:
                gacVar = new ycc();
                break;
            case 1205698681:
                gacVar = new eec();
                break;
            case 1217033015:
                gacVar = new sac((byte) 0);
                break;
            case 1223234306:
                gacVar = new obc();
                break;
            case 1250688640:
                gacVar = new dbc();
                break;
            case 1345295095:
                gacVar = new ccc();
                break;
            case 1348510708:
                gacVar = new cdc();
                break;
            case 1371385889:
                gacVar = new fbc();
                break;
            case TLRPC.TL_messageActionUserJoined.constructor /* 1431655760 */:
                gacVar = new TLRPC.TL_messageActionUserJoined();
                break;
            case TLRPC.TL_messageActionUserUpdatedPhoto.constructor /* 1431655761 */:
                gacVar = new TLRPC.TL_messageActionUserUpdatedPhoto();
                break;
            case TLRPC.TL_messageActionTTLChange.constructor /* 1431655762 */:
                gacVar = new TLRPC.TL_messageActionTTLChange();
                break;
            case TLRPC.TL_messageActionCreatedBroadcastList.constructor /* 1431655767 */:
                gacVar = new TLRPC.TL_messageActionCreatedBroadcastList();
                break;
            case TLRPC.TL_messageActionLoginUnknownLocation.constructor /* 1431655925 */:
                gacVar = new TLRPC.TL_messageActionLoginUnknownLocation();
                break;
            case TLRPC.TL_messageEncryptedAction.constructor /* 1431655927 */:
                gacVar = new TLRPC.TL_messageEncryptedAction();
                break;
            case 1456486804:
                gacVar = new nbc();
                break;
            case 1474192222:
                gacVar = new tdc();
                break;
            case 1562426088:
                gacVar = new mac();
                break;
            case 1581055051:
                gacVar = new sac((byte) 1);
                break;
            case TLRPC.TL_messageActionGiftCode_layer189.constructor /* 1737240073 */:
                gacVar = new TLRPC.TL_messageActionGiftCode_layer189();
                break;
            case 1773716671:
                gacVar = new cec();
                break;
            case 1777932024:
                gacVar = new vdc();
                break;
            case 1818391802:
                gacVar = new qbc();
                break;
            case 1940760427:
                gacVar = new kdc();
                break;
            case 1991897370:
                gacVar = new dcc();
                break;
            case 2000845012:
                gacVar = new jdc();
                break;
            case 2047704898:
                gacVar = new zbc();
                break;
            case 2115768711:
                gacVar = new ldc();
                break;
            case 2144015272:
                gacVar = new yac();
                break;
            default:
                gacVar = null;
                break;
        }
        return (gac) TLObject.TLdeserialize("MessageAction", gacVar, inputSerializedData, i, z);
    }
}
