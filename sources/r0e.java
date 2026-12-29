// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r0e extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ r0e(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        xdd xddVar;
        ohd ohdVar;
        emd emdVar;
        switch (this.a) {
            case 0:
                return (f0c) TLObject.TLdeserialize("defaultHistoryTTL", 1135897376 != i ? null : new f0c(), inputSerializedData, i, z);
            case 1:
                if (718878489 != i) {
                    xddVar = null;
                } else {
                    xddVar = new xdd();
                    xddVar.filters = new ArrayList<>();
                }
                return (xdd) TLObject.TLdeserialize("messages.dialogFilters", xddVar, inputSerializedData, i, z);
            case 2:
                return ded.a(inputSerializedData, i, z);
            case 3:
                return y1d.a(inputSerializedData, i, z);
            case 4:
                if (-1144199998 != i) {
                    ohdVar = null;
                } else {
                    ohdVar = new ohd();
                    ohdVar.rates = new ArrayList<>();
                }
                return (ohd) TLObject.TLdeserialize("payments.currencyRates", ohdVar, inputSerializedData, i, z);
            case 5:
                return d0c.a(inputSerializedData, i, z);
            case 6:
                return (vjd) TLObject.TLdeserialize("premium.myBoosts", -1696454430 != i ? null : new vjd(), inputSerializedData, i, z);
            case 7:
                return y1d.a(inputSerializedData, i, z);
            case 8:
                return odd.a(inputSerializedData, i, z);
            case 9:
                return (ukd) TLObject.TLdeserialize("toncenter.streamingUrl", 428373505 != i ? null : new ukd(), inputSerializedData, i, z);
            case 10:
                return eld.a(inputSerializedData, i, z);
            case 11:
                return (vld) TLObject.TLdeserialize("wallet.existingBalance", -1108800883 != i ? null : new vld(), inputSerializedData, i, z);
            case 12:
                return y1d.a(inputSerializedData, i, z);
            case 13:
                return (zld) TLObject.TLdeserialize("wallet.proofChallenge", -1713105145 != i ? null : new zld(), inputSerializedData, i, z);
            case 14:
                return u4d.a(inputSerializedData, i, z);
            default:
                if (236939414 != i) {
                    emdVar = null;
                } else {
                    emdVar = new emd();
                    emdVar.sessions = new ArrayList<>();
                }
                return (emd) TLObject.TLdeserialize("wallet.tonConnectSessions", emdVar, inputSerializedData, i, z);
        }
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "messages.getDefaultHistoryTTL";
            case 1:
                return "messages.getDialogFilters";
            case 2:
                return "messages.getEmojiGameInfo";
            case 3:
                return "messages.getPaidReactionPrivacy";
            case 4:
                return "payments.getCurrencyRates";
            case 5:
                return "phone.getCallConfig";
            case 6:
                return "premium.getMyBoosts";
            case 7:
                return "stories.getAllReadPeerStories";
            case 8:
                return "stories.getChatsToSend";
            case 9:
                return "toncenter.getStreamingUrl";
            case 10:
                return "updates.getState";
            case 11:
                return "wallet.getExistingWaltBalance";
            case 12:
                return "wallet.getGaslessInfo";
            case 13:
                return "wallet.getProofChallenge";
            case 14:
                return "wallet.getState";
            default:
                return "wallet.tonConnectGetSessions";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1703637384);
                break;
            case 1:
                outputSerializedData.writeInt32(-271283063);
                break;
            case 2:
                outputSerializedData.writeInt32(-75592537);
                break;
            case 3:
                outputSerializedData.writeInt32(1193563562);
                break;
            case 4:
                outputSerializedData.writeInt32(-749108248);
                break;
            case 5:
                outputSerializedData.writeInt32(1430593449);
                break;
            case 6:
                outputSerializedData.writeInt32(199719754);
                break;
            case 7:
                outputSerializedData.writeInt32(-1688541191);
                break;
            case 8:
                outputSerializedData.writeInt32(-1519744160);
                break;
            case 9:
                outputSerializedData.writeInt32(-844143673);
                break;
            case 10:
                outputSerializedData.writeInt32(-304838614);
                break;
            case 11:
                outputSerializedData.writeInt32(1763656544);
                break;
            case 12:
                outputSerializedData.writeInt32(1949167777);
                break;
            case 13:
                outputSerializedData.writeInt32(539354775);
                break;
            case 14:
                outputSerializedData.writeInt32(-1417432262);
                break;
            default:
                outputSerializedData.writeInt32(-1476414098);
                break;
        }
    }
}
