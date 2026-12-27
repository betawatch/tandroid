// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sqc extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ sqc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        nfc nfcVar;
        rfc rfcVar;
        yfc yfcVar;
        sgc sgcVar;
        blc blcVar;
        hkc hkcVar;
        umc umcVar;
        switch (this.a) {
            case 0:
                return (b0c) TLObject.TLdeserialize("accountDaysTTL", -1194283041 != i ? null : new b0c(), inputSerializedData, i, z);
            case 1:
                return (mfc) TLObject.TLdeserialize("account.autoDownloadSettings", 1674235686 != i ? null : new mfc(), inputSerializedData, i, z);
            case 2:
                if (-331111727 != i) {
                    nfcVar = null;
                } else {
                    nfcVar = new nfc();
                    nfcVar.links = new ArrayList<>();
                    nfcVar.chats = new ArrayList<>();
                    nfcVar.users = new ArrayList<>();
                }
                return (nfc) TLObject.TLdeserialize("account.businessChatLinks", nfcVar, inputSerializedData, i, z);
            case 3:
                if (400029819 != i) {
                    rfcVar = null;
                } else {
                    rfcVar = new rfc();
                    rfcVar.connected_bots = new ArrayList<>();
                    rfcVar.users = new ArrayList<>();
                }
                return (rfc) TLObject.TLdeserialize("account.connectedBots", rfcVar, inputSerializedData, i, z);
            case 4:
                return (sfc) TLObject.TLdeserialize("account.contentSettings", 1474462241 != i ? null : new sfc(), inputSerializedData, i, z);
            case 5:
                if (-119494116 != i) {
                    yfcVar = null;
                } else {
                    yfcVar = new yfc();
                    yfcVar.passkeys = new ArrayList<>();
                }
                return (yfc) TLObject.TLdeserialize("account.passkeys", yfcVar, inputSerializedData, i, z);
            case 6:
                if (-313079300 != i) {
                    sgcVar = null;
                } else {
                    sgcVar = new sgc();
                    sgcVar.authorizations = new ArrayList<>();
                    sgcVar.users = new ArrayList<>();
                }
                return (sgc) TLObject.TLdeserialize("account.webAuthorizations", sgcVar, inputSerializedData, i, z);
            case 7:
                return (xfc) TLObject.TLdeserialize("account.passkeyRegistrationOptions", -513057567 != i ? null : new xfc(), inputSerializedData, i, z);
            case 8:
                return (kgc) TLObject.TLdeserialize("account.simBindNonce", -531519848 != i ? null : new kgc(), inputSerializedData, i, z);
            case 9:
                return (zfc) TLObject.TLdeserialize("account.ResetPasswordResult", i != -478701471 ? i != -383330754 ? i != -370148227 ? null : new cgc() : new bgc() : new agc(), inputSerializedData, i, z);
            case 10:
                return (chc) TLObject.TLdeserialize("auth.passwordRecovery", 326715557 != i ? null : new chc(), inputSerializedData, i, z);
            case 11:
                return yjc.a(inputSerializedData, i, z);
            case 12:
                if (-1456996667 != i) {
                    blcVar = null;
                } else {
                    blcVar = new blc();
                    blcVar.dates = new ArrayList<>();
                    blcVar.chats = new ArrayList<>();
                    blcVar.users = new ArrayList<>();
                }
                return (blc) TLObject.TLdeserialize("messages.inactiveChats", blcVar, inputSerializedData, i, z);
            case 13:
                return yjc.a(inputSerializedData, i, z);
            case 14:
                return (t1c) TLObject.TLdeserialize("exportedContactToken", 1103040667 != i ? null : new t1c(), inputSerializedData, i, z);
            case 15:
                return (vhc) TLObject.TLdeserialize("contacts.contactBirthdays", 290452237 != i ? null : new vhc(), inputSerializedData, i, z);
            case 16:
                return b2c.a(inputSerializedData, i, z);
            case 17:
                return (wic) TLObject.TLdeserialize("help.inviteText", 415997816 != i ? null : new wic(), inputSerializedData, i, z);
            case 18:
                return (t4c) TLObject.TLdeserialize("nearestDc", -1910892683 != i ? null : new t4c(), inputSerializedData, i, z);
            case 19:
                return (hjc) TLObject.TLdeserialize("help.support", 398898678 != i ? null : new hjc(), inputSerializedData, i, z);
            case 20:
                return (ijc) TLObject.TLdeserialize("help.TermsOfServiceUpdate", i != -483352705 ? i != 686618977 ? null : new jjc() : new kjc(), inputSerializedData, i, z);
            case 21:
                return (f1c) TLObject.TLdeserialize("defaultHistoryTTL", 1135897376 != i ? null : new f1c(), inputSerializedData, i, z);
            case 22:
                if (718878489 != i) {
                    hkcVar = null;
                } else {
                    hkcVar = new hkc();
                    hkcVar.filters = new ArrayList<>();
                }
                return (hkc) TLObject.TLdeserialize("messages.dialogFilters", hkcVar, inputSerializedData, i, z);
            case 23:
                if (-1144199998 != i) {
                    umcVar = null;
                } else {
                    umcVar = new umc();
                    umcVar.rates = new ArrayList<>();
                }
                return (umc) TLObject.TLdeserialize("payments.currencyRates", umcVar, inputSerializedData, i, z);
            case 24:
                return e1c.a(inputSerializedData, i, z);
            case 25:
                return (hoc) TLObject.TLdeserialize("premium.myBoosts", -1696454430 != i ? null : new hoc(), inputSerializedData, i, z);
            case 26:
                return yjc.a(inputSerializedData, i, z);
            case 27:
                return (voc) TLObject.TLdeserialize("toncenter.streamingUrl", 428373505 != i ? null : new voc(), inputSerializedData, i, z);
            default:
                return (kpc) TLObject.TLdeserialize("wallet.existingBalance", -1108800883 != i ? null : new kpc(), inputSerializedData, i, z);
        }
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "account.getAccountTTL";
            case 1:
                return "account.getAutoDownloadSettings";
            case 2:
                return "account.getBusinessChatLinks";
            case 3:
                return "account.getConnectedBots";
            case 4:
                return "account.getContentSettings";
            case 5:
                return "account.getPasskeys";
            case 6:
                return "account.getWebAuthorizations";
            case 7:
                return "account.initPasskeyRegistration";
            case 8:
                return "account.requestSimBindNative";
            case 9:
                return "account.resetPassword";
            case 10:
                return "auth.requestPasswordRecovery";
            case 11:
                return "channels.getGroupsForDiscussion";
            case 12:
                return "channels.getInactiveChannels";
            case 13:
                return "communities.getJoinedCommunities";
            case 14:
                return "contacts.exportContactToken";
            case 15:
                return "contacts.getBirthdays";
            case 16:
                return "feed.getSettings";
            case 17:
                return "help.getInviteText";
            case 18:
                return "help.getNearestDc";
            case 19:
                return "help.getSupport";
            case 20:
                return "help.getTermsOfServiceUpdate";
            case 21:
                return "messages.getDefaultHistoryTTL";
            case 22:
                return "messages.getDialogFilters";
            case 23:
                return "payments.getCurrencyRates";
            case 24:
                return "phone.getCallConfig";
            case 25:
                return "premium.getMyBoosts";
            case 26:
                return "stories.getChatsToSend";
            case 27:
                return "toncenter.getStreamingUrl";
            default:
                return "wallet.getExistingWaltBalance";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(150761757);
                break;
            case 1:
                outputSerializedData.writeInt32(1457130303);
                break;
            case 2:
                outputSerializedData.writeInt32(1869667809);
                break;
            case 3:
                outputSerializedData.writeInt32(1319421967);
                break;
            case 4:
                outputSerializedData.writeInt32(-1952756306);
                break;
            case 5:
                outputSerializedData.writeInt32(-367063982);
                break;
            case 6:
                outputSerializedData.writeInt32(405695855);
                break;
            case 7:
                outputSerializedData.writeInt32(1117079528);
                break;
            case 8:
                outputSerializedData.writeInt32(1351613444);
                break;
            case 9:
                outputSerializedData.writeInt32(-1828139493);
                break;
            case 10:
                outputSerializedData.writeInt32(-661144474);
                break;
            case 11:
                outputSerializedData.writeInt32(-170208392);
                break;
            case 12:
                outputSerializedData.writeInt32(300429806);
                break;
            case 13:
                outputSerializedData.writeInt32(-1503401936);
                break;
            case 14:
                outputSerializedData.writeInt32(-127582169);
                break;
            case 15:
                outputSerializedData.writeInt32(-621959068);
                break;
            case 16:
                outputSerializedData.writeInt32(-935281209);
                break;
            case 17:
                outputSerializedData.writeInt32(1295590211);
                break;
            case 18:
                outputSerializedData.writeInt32(531836966);
                break;
            case 19:
                outputSerializedData.writeInt32(-1663104819);
                break;
            case 20:
                outputSerializedData.writeInt32(749019089);
                break;
            case 21:
                outputSerializedData.writeInt32(1703637384);
                break;
            case 22:
                outputSerializedData.writeInt32(-271283063);
                break;
            case 23:
                outputSerializedData.writeInt32(-749108248);
                break;
            case 24:
                outputSerializedData.writeInt32(1430593449);
                break;
            case 25:
                outputSerializedData.writeInt32(199719754);
                break;
            case 26:
                outputSerializedData.writeInt32(-1519744160);
                break;
            case 27:
                outputSerializedData.writeInt32(-844143673);
                break;
            default:
                outputSerializedData.writeInt32(1763656544);
                break;
        }
    }
}
