// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class b9c extends TLObject {
    public String address;
    public long amount;
    public j0c call;
    public long channel_id;
    public long chat_id;
    public long cryptoAmount;
    public String cryptoCurrency;
    public String currency;
    public int days;
    public int duration;
    public ypb encryptedAction;
    public int flags;
    public u9d newUserPhoto;
    public TLRPC.Photo photo;
    public ymc reason;
    public boolean recurring_init;
    public int score;
    public int subscription_until_date;
    public String title;
    public long total_amount;
    public int ttl;
    public long user_id;
    public ArrayList<Long> users = new ArrayList<>();
    public boolean video;
    public mbd wallpaper;

    public static b9c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2132731265:
                tLObject = new lbc();
                break;
            case -2068281992:
                tLObject = new dbc();
                break;
            case -2015170219:
                tLObject = new pac();
                break;
            case -1892568281:
                tLObject = new jbc();
                break;
            case -1834538890:
                tLObject = new fac();
                break;
            case -1825969613:
                tLObject = new sac();
                break;
            case -1799538451:
                tLObject = new mbc();
                break;
            case -1787656893:
                tLObject = new hcc((byte) 4);
                break;
            case -1781355374:
                tLObject = new j9c();
                break;
            case -1780625559:
                tLObject = new ncc();
                break;
            case -1780220945:
                tLObject = new q9c();
                break;
            case -1776926890:
                tLObject = new kbc((byte) 1);
                break;
            case -1730095465:
                tLObject = new gac();
                break;
            case -1682706620:
                tLObject = new icc((byte) 0);
                break;
            case -1650340500:
                tLObject = new nbc();
                break;
            case -1615153660:
                tLObject = new vac();
                break;
            case -1539362612:
                tLObject = new r9c();
                break;
            case -1503425638:
                tLObject = new p9c();
                break;
            case -1475391004:
                tLObject = new nac();
                break;
            case -1465661799:
                tLObject = new mac();
                break;
            case -1441072131:
                tLObject = new acc();
                break;
            case -1434950843:
                tLObject = new wbc();
                break;
            case -1410748418:
                tLObject = new f9c();
                break;
            case -1407246387:
                tLObject = new fbc();
                break;
            case -1394619519:
                tLObject = new hcc((byte) 1);
                break;
            case -1341372510:
                tLObject = new pbc();
                break;
            case -1336546578:
                tLObject = new l9c();
                break;
            case -1333866363:
                tLObject = new zac();
                break;
            case -1316338916:
                tLObject = new scc();
                break;
            case -1297179892:
                tLObject = new s9c();
                break;
            case -1281329567:
                tLObject = new uac();
                break;
            case -1262252875:
                tLObject = new ucc();
                break;
            case -1247687078:
                tLObject = new u9c();
                break;
            case -1230047312:
                tLObject = new eac();
                break;
            case -1189364422:
                tLObject = new vbc();
                break;
            case -1136350937:
                tLObject = new ybc();
                break;
            case -1126755303:
                tLObject = new ebc();
                break;
            case -1119368275:
                tLObject = new o9c();
                break;
            case -1082301070:
                tLObject = new bbc();
                break;
            case -1065845395:
                tLObject = new bcc();
                break;
            case -1064024032:
                tLObject = new rcc();
                break;
            case -1043140154:
                tLObject = new cbc();
                break;
            case -988359047:
                tLObject = new e9c();
                break;
            case -970673810:
                tLObject = new hbc();
                break;
            case -940721021:
                occ occVar = new occ();
                occVar.list = new ArrayList<>();
                tLObject = occVar;
                break;
            case -935499028:
                tLObject = new kac((byte) 0);
                break;
            case -872240531:
                tLObject = new d9c();
                break;
            case -864265079:
                pcc pccVar = new pcc();
                pccVar.completed = new ArrayList<>();
                pccVar.incompleted = new ArrayList<>();
                tLObject = pccVar;
                break;
            case TLRPC.TL_messageActionGiftCode_layer167.constructor /* -758129906 */:
                tLObject = new TLRPC.TL_messageActionGiftCode_layer167();
                break;
            case -655036249:
                tLObject = new icc((byte) 2);
                break;
            case -648257196:
                ubc ubcVar = new ubc();
                ubcVar.types = new ArrayList<>();
                tLObject = ubcVar;
                break;
            case -614898352:
                tLObject = new icc((byte) 4);
                break;
            case -519864430:
                tLObject = new z9c();
                break;
            case -511160261:
                tLObject = new i9c();
                break;
            case -452349573:
                tLObject = new g9c();
                break;
            case -423422686:
                tLObject = new hcc((byte) 5);
                break;
            case -404267113:
                tLObject = new c9c();
                break;
            case ccc.constructor /* -366202413 */:
                tLObject = new ccc();
                break;
            case -365344535:
                tLObject = new k9c();
                break;
            case -339958837:
                tLObject = new x9c();
                break;
            case -293988970:
                tLObject = new lcc();
                break;
            case -229775366:
                tLObject = new icc((byte) 3);
                break;
            case -202219658:
                tLObject = new cac();
                break;
            case -123931160:
                tLObject = new w9c();
                break;
            case -85549226:
                tLObject = new dac();
                break;
            case -25742243:
                tLObject = new rbc();
                break;
            case -6288180:
                tLObject = new ibc();
                break;
            case 51520707:
                tLObject = new v9c();
                break;
            case 139818551:
                tLObject = new icc((byte) 1);
                break;
            case 228168278:
                tLObject = new qcc();
                break;
            case 365886720:
                tLObject = new m9c();
                break;
            case 375414334:
                tLObject = new yac();
                break;
            case 638024601:
                tLObject = new hcc((byte) 0);
                break;
            case 715107781:
                tLObject = new qac();
                break;
            case 747579941:
                tLObject = new jcc();
                break;
            case 775611918:
                tLObject = new hcc((byte) 2);
                break;
            case 805187450:
                bac bacVar = new bac();
                bacVar.other_participants = new ArrayList<>();
                tLObject = bacVar;
                break;
            case 827428507:
                tLObject = new qbc();
                break;
            case hac.constructor /* 834962247 */:
                tLObject = new hac();
                break;
            case 858499565:
                tLObject = new oac();
                break;
            case 888627955:
                tLObject = new hcc((byte) 3);
                break;
            case 888697961:
                tLObject = new rac();
                break;
            case 966161628:
                tLObject = new obc();
                break;
            case 1007897979:
                tLObject = new zbc();
                break;
            case 1042781114:
                tLObject = new abc();
                break;
            case 1080663248:
                tLObject = new kbc((byte) 0);
                break;
            case 1102307842:
                tLObject = new gbc();
                break;
            case 1145726312:
                tLObject = new dcc();
                break;
            case 1171632161:
                tLObject = new lac();
                break;
            case TLRPC.TL_messageActionStarGift_layer211.constructor /* 1192749220 */:
                tLObject = new TLRPC.TL_messageActionStarGift_layer211();
                break;
            case 1200788123:
                tLObject = new sbc();
                break;
            case 1205698681:
                tLObject = new vcc();
                break;
            case 1217033015:
                tLObject = new n9c((byte) 0);
                break;
            case 1223234306:
                tLObject = new jac();
                break;
            case 1250688640:
                tLObject = new y9c();
                break;
            case 1345295095:
                tLObject = new wac();
                break;
            case 1348510708:
                tLObject = new xbc();
                break;
            case 1371385889:
                tLObject = new aac();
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
            case 1456486804:
                tLObject = new iac();
                break;
            case 1474192222:
                tLObject = new kcc();
                break;
            case 1562426088:
                tLObject = new h9c();
                break;
            case 1581055051:
                tLObject = new n9c((byte) 1);
                break;
            case TLRPC.TL_messageActionGiftCode_layer189.constructor /* 1737240073 */:
                tLObject = new TLRPC.TL_messageActionGiftCode_layer189();
                break;
            case 1773716671:
                tLObject = new tcc();
                break;
            case 1777932024:
                tLObject = new mcc();
                break;
            case 1818391802:
                tLObject = new kac((byte) 1);
                break;
            case 1940760427:
                tLObject = new fcc();
                break;
            case 1991897370:
                tLObject = new xac();
                break;
            case 2000845012:
                tLObject = new ecc();
                break;
            case 2047704898:
                tLObject = new tac();
                break;
            case 2115768711:
                tLObject = new gcc();
                break;
            case 2144015272:
                tLObject = new t9c();
                break;
            default:
                tLObject = null;
                break;
        }
        return (b9c) TLObject.TLdeserialize("MessageAction", tLObject, inputSerializedData, i, z);
    }
}
