// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class fec extends TLObject implements TLJsonBuilder.Serializable, TLJsonParser.Deserializable {
    public boolean collapsed;
    public int flags;
    public String language;
    public int length;
    public int offset;
    public String url;

    public static fec TLJsonDeserialize(TLJsonParser tLJsonParser) {
        TLJsonParser.Deserializable yecVar;
        String readString = tLJsonParser.readString("_", "");
        readString.getClass();
        switch (readString) {
            case "messageEntityPre":
                yecVar = new yec();
                break;
            case "messageEntityUrl":
                yecVar = new ffc();
                break;
            case "messageEntityBotCommand":
                yecVar = new kec();
                break;
            case "messageEntityTextUrl":
                yecVar = new bfc();
                break;
            case "messageEntityItalic":
                yecVar = new uec();
                break;
            case "messageEntityTonAddress":
                yecVar = new cfc();
                break;
            case "messageEntityMentionName":
                yecVar = new wec();
                break;
            case "messageEntityUnknown":
                yecVar = new efc();
                break;
            case "messageEntityStrike":
                yecVar = new afc();
                break;
            case "messageEntityCashtag":
                yecVar = new lec();
                break;
            case "messageEntityFormattedDate":
                yecVar = new sec();
                break;
            case "messageEntityHashtag":
                yecVar = new tec();
                break;
            case "messageEntityMention":
                yecVar = new vec();
                break;
            case "messageEntityUnderline":
                yecVar = new dfc();
                break;
            case "messageEntityDiffDelete":
                yecVar = new oec();
                break;
            case "messageEntityDiffReplace":
                yecVar = new qec();
                break;
            case "messageEntityDiffInsert":
                yecVar = new pec();
                break;
            case "messageEntityBlockquote":
                yecVar = new iec();
                break;
            case "messageEntityCustomEmoji":
                yecVar = new nec();
                break;
            case "messageEntityEmail":
                yecVar = new rec();
                break;
            case "messageEntityPhone":
                yecVar = new xec();
                break;
            case "messageEntityBankCard":
                yecVar = new hec();
                break;
            case "messageEntityBold":
                yecVar = new jec();
                break;
            case "messageEntityCode":
                yecVar = new mec();
                break;
            case "messageEntitySpoiler":
                yecVar = new zec();
                break;
            default:
                yecVar = null;
                break;
        }
        return (fec) TLJsonParser.deserialize(yecVar, tLJsonParser);
    }

    public static fec TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject uecVar;
        switch (i) {
            case -2106619040:
                uecVar = new uec();
                break;
            case -1874147385:
                uecVar = new sec();
                break;
            case -1687559349:
                uecVar = new xec();
                break;
            case -1672577397:
                uecVar = new dfc();
                break;
            case -1148011883:
                uecVar = new efc();
                break;
            case -1117713463:
                uecVar = new jec();
                break;
            case -1090087980:
                uecVar = new afc();
                break;
            case -960371289:
                uecVar = new qec();
                break;
            case -925956616:
                uecVar = new nec();
                break;
            case wec.constructor /* -595914432 */:
                uecVar = new wec();
                break;
            case iec.constructor /* -238245204 */:
                uecVar = new iec();
                break;
            case -100378723:
                uecVar = new vec();
                break;
            case -39075891:
                uecVar = new cfc();
                break;
            case TLRPC.TL_messageEntityBlockquote_layer180.constructor /* 34469328 */:
                uecVar = new TLRPC.TL_messageEntityBlockquote_layer180();
                break;
            case 106086853:
                uecVar = new oec();
                break;
            case 546203849:
                uecVar = new gec();
                break;
            case 681706865:
                uecVar = new mec();
                break;
            case 852137487:
                uecVar = new zec();
                break;
            case TLRPC.TL_messageEntityMentionName_layer131.constructor /* 892193368 */:
                uecVar = new TLRPC.TL_messageEntityMentionName_layer131();
                break;
            case 1280209983:
                uecVar = new lec();
                break;
            case 1692693954:
                uecVar = new rec();
                break;
            case 1827637959:
                uecVar = new kec();
                break;
            case 1859134776:
                uecVar = new ffc();
                break;
            case 1868782349:
                uecVar = new tec();
                break;
            case 1903653142:
                uecVar = new pec();
                break;
            case 1938967520:
                uecVar = new yec();
                break;
            case 1981704948:
                uecVar = new hec();
                break;
            case 1990644519:
                uecVar = new bfc();
                break;
            default:
                uecVar = null;
                break;
        }
        return (fec) TLObject.TLdeserialize("MessageEntity", uecVar, inputSerializedData, i, z);
    }
}
