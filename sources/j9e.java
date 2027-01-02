// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j9e extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ j9e(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        imd imdVar;
        iqd iqdVar;
        lvd lvdVar;
        switch (this.a) {
            case 0:
                return k8d.a(inputSerializedData, i, z);
            case 1:
                return (jrb) TLObject.TLdeserialize("defaultHistoryTTL", 1135897376 != i ? null : new jrb(), inputSerializedData, i, z);
            case 2:
                if (718878489 != i) {
                    imdVar = null;
                } else {
                    imdVar = new imd();
                    imdVar.filters = new ArrayList<>();
                }
                return (imd) TLObject.TLdeserialize("messages.dialogFilters", imdVar, inputSerializedData, i, z);
            case 3:
                return pmd.a(inputSerializedData, i, z);
            case 4:
                return k8d.a(inputSerializedData, i, z);
            case 5:
                if (-1144199998 != i) {
                    iqdVar = null;
                } else {
                    iqdVar = new iqd();
                    iqdVar.rates = new ArrayList<>();
                }
                return (iqd) TLObject.TLdeserialize("payments.currencyRates", iqdVar, inputSerializedData, i, z);
            case 6:
                return vpb.a(inputSerializedData, i, z);
            case 7:
                return (vsd) TLObject.TLdeserialize("premium.myBoosts", -1696454430 != i ? null : new vsd(), inputSerializedData, i, z);
            case 8:
                return k8d.a(inputSerializedData, i, z);
            case 9:
                return zld.a(inputSerializedData, i, z);
            case 10:
                return (utd) TLObject.TLdeserialize("toncenter.streamingUrl", 428373505 != i ? null : new utd(), inputSerializedData, i, z);
            case 11:
                return eud.a(inputSerializedData, i, z);
            case 12:
                return (yud) TLObject.TLdeserialize("wallet.existingBalance", -1108800883 != i ? null : new yud(), inputSerializedData, i, z);
            case 13:
                return k8d.a(inputSerializedData, i, z);
            case 14:
                return (dvd) TLObject.TLdeserialize("wallet.proofChallenge", -1713105145 != i ? null : new dvd(), inputSerializedData, i, z);
            case 15:
                return fvd.a(inputSerializedData, i, z);
            case 16:
                return ecd.a(inputSerializedData, i, z);
            default:
                if (236939414 != i) {
                    lvdVar = null;
                } else {
                    lvdVar = new lvd();
                    lvdVar.sessions = new ArrayList<>();
                }
                return (lvd) TLObject.TLdeserialize("wallet.tonConnectSessions", lvdVar, inputSerializedData, i, z);
        }
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "messages.getAllDrafts";
            case 1:
                return "messages.getDefaultHistoryTTL";
            case 2:
                return "messages.getDialogFilters";
            case 3:
                return "messages.getEmojiGameInfo";
            case 4:
                return "messages.getPaidReactionPrivacy";
            case 5:
                return "payments.getCurrencyRates";
            case 6:
                return "phone.getCallConfig";
            case 7:
                return "premium.getMyBoosts";
            case 8:
                return "stories.getAllReadPeerStories";
            case 9:
                return "stories.getChatsToSend";
            case 10:
                return "toncenter.getStreamingUrl";
            case 11:
                return "updates.getState";
            case 12:
                return "wallet.getExistingWaltBalance";
            case 13:
                return "wallet.getGaslessInfo";
            case 14:
                return "wallet.getProofChallenge";
            case 15:
                return "wallet.getStakingInfo";
            case 16:
                return "wallet.getState";
            default:
                return "wallet.tonConnectGetSessions";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1782549861);
                break;
            case 1:
                outputSerializedData.writeInt32(1703637384);
                break;
            case 2:
                outputSerializedData.writeInt32(-271283063);
                break;
            case 3:
                outputSerializedData.writeInt32(-75592537);
                break;
            case 4:
                outputSerializedData.writeInt32(1193563562);
                break;
            case 5:
                outputSerializedData.writeInt32(-749108248);
                break;
            case 6:
                outputSerializedData.writeInt32(1430593449);
                break;
            case 7:
                outputSerializedData.writeInt32(199719754);
                break;
            case 8:
                outputSerializedData.writeInt32(-1688541191);
                break;
            case 9:
                outputSerializedData.writeInt32(-1519744160);
                break;
            case 10:
                outputSerializedData.writeInt32(-844143673);
                break;
            case 11:
                outputSerializedData.writeInt32(-304838614);
                break;
            case 12:
                outputSerializedData.writeInt32(1763656544);
                break;
            case 13:
                outputSerializedData.writeInt32(1949167777);
                break;
            case 14:
                outputSerializedData.writeInt32(539354775);
                break;
            case 15:
                outputSerializedData.writeInt32(-1487040261);
                break;
            case 16:
                outputSerializedData.writeInt32(-1417432262);
                break;
            default:
                outputSerializedData.writeInt32(-1476414098);
                break;
        }
    }
}
