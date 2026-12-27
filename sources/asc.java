// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class asc extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ asc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        vgc vgcVar;
        zgc zgcVar;
        ghc ghcVar;
        aic aicVar;
        jmc jmcVar;
        plc plcVar;
        coc cocVar;
        switch (this.a) {
            case 0:
                return (i1c) TLObject.TLdeserialize("accountDaysTTL", -1194283041 != i ? null : new i1c(), inputSerializedData, i, z);
            case 1:
                return (ugc) TLObject.TLdeserialize("account.autoDownloadSettings", 1674235686 != i ? null : new ugc(), inputSerializedData, i, z);
            case 2:
                if (-331111727 != i) {
                    vgcVar = null;
                } else {
                    vgcVar = new vgc();
                    vgcVar.links = new ArrayList<>();
                    vgcVar.chats = new ArrayList<>();
                    vgcVar.users = new ArrayList<>();
                }
                return (vgc) TLObject.TLdeserialize("account.businessChatLinks", vgcVar, inputSerializedData, i, z);
            case 3:
                if (400029819 != i) {
                    zgcVar = null;
                } else {
                    zgcVar = new zgc();
                    zgcVar.connected_bots = new ArrayList<>();
                    zgcVar.users = new ArrayList<>();
                }
                return (zgc) TLObject.TLdeserialize("account.connectedBots", zgcVar, inputSerializedData, i, z);
            case 4:
                return (ahc) TLObject.TLdeserialize("account.contentSettings", 1474462241 != i ? null : new ahc(), inputSerializedData, i, z);
            case 5:
                if (-119494116 != i) {
                    ghcVar = null;
                } else {
                    ghcVar = new ghc();
                    ghcVar.passkeys = new ArrayList<>();
                }
                return (ghc) TLObject.TLdeserialize("account.passkeys", ghcVar, inputSerializedData, i, z);
            case 6:
                if (-313079300 != i) {
                    aicVar = null;
                } else {
                    aicVar = new aic();
                    aicVar.authorizations = new ArrayList<>();
                    aicVar.users = new ArrayList<>();
                }
                return (aic) TLObject.TLdeserialize("account.webAuthorizations", aicVar, inputSerializedData, i, z);
            case 7:
                return (fhc) TLObject.TLdeserialize("account.passkeyRegistrationOptions", -513057567 != i ? null : new fhc(), inputSerializedData, i, z);
            case 8:
                return (shc) TLObject.TLdeserialize("account.simBindNonce", -531519848 != i ? null : new shc(), inputSerializedData, i, z);
            case 9:
                return (hhc) TLObject.TLdeserialize("account.ResetPasswordResult", i != -478701471 ? i != -383330754 ? i != -370148227 ? null : new khc() : new jhc() : new ihc(), inputSerializedData, i, z);
            case 10:
                return (kic) TLObject.TLdeserialize("auth.passwordRecovery", 326715557 != i ? null : new kic(), inputSerializedData, i, z);
            case 11:
                return glc.a(inputSerializedData, i, z);
            case 12:
                if (-1456996667 != i) {
                    jmcVar = null;
                } else {
                    jmcVar = new jmc();
                    jmcVar.dates = new ArrayList<>();
                    jmcVar.chats = new ArrayList<>();
                    jmcVar.users = new ArrayList<>();
                }
                return (jmc) TLObject.TLdeserialize("messages.inactiveChats", jmcVar, inputSerializedData, i, z);
            case 13:
                return glc.a(inputSerializedData, i, z);
            case 14:
                return (a3c) TLObject.TLdeserialize("exportedContactToken", 1103040667 != i ? null : new a3c(), inputSerializedData, i, z);
            case 15:
                return (djc) TLObject.TLdeserialize("contacts.contactBirthdays", 290452237 != i ? null : new djc(), inputSerializedData, i, z);
            case 16:
                return i3c.a(inputSerializedData, i, z);
            case 17:
                return (ekc) TLObject.TLdeserialize("help.inviteText", 415997816 != i ? null : new ekc(), inputSerializedData, i, z);
            case 18:
                return (b6c) TLObject.TLdeserialize("nearestDc", -1910892683 != i ? null : new b6c(), inputSerializedData, i, z);
            case 19:
                return (pkc) TLObject.TLdeserialize("help.support", 398898678 != i ? null : new pkc(), inputSerializedData, i, z);
            case 20:
                return (qkc) TLObject.TLdeserialize("help.TermsOfServiceUpdate", i != -483352705 ? i != 686618977 ? null : new rkc() : new skc(), inputSerializedData, i, z);
            case 21:
                return (m2c) TLObject.TLdeserialize("defaultHistoryTTL", 1135897376 != i ? null : new m2c(), inputSerializedData, i, z);
            case 22:
                if (718878489 != i) {
                    plcVar = null;
                } else {
                    plcVar = new plc();
                    plcVar.filters = new ArrayList<>();
                }
                return (plc) TLObject.TLdeserialize("messages.dialogFilters", plcVar, inputSerializedData, i, z);
            case 23:
                if (-1144199998 != i) {
                    cocVar = null;
                } else {
                    cocVar = new coc();
                    cocVar.rates = new ArrayList<>();
                }
                return (coc) TLObject.TLdeserialize("payments.currencyRates", cocVar, inputSerializedData, i, z);
            case 24:
                return l2c.a(inputSerializedData, i, z);
            case 25:
                return (ppc) TLObject.TLdeserialize("premium.myBoosts", -1696454430 != i ? null : new ppc(), inputSerializedData, i, z);
            case 26:
                return glc.a(inputSerializedData, i, z);
            case 27:
                return (dqc) TLObject.TLdeserialize("toncenter.streamingUrl", 428373505 != i ? null : new dqc(), inputSerializedData, i, z);
            default:
                return (sqc) TLObject.TLdeserialize("wallet.existingBalance", -1108800883 != i ? null : new sqc(), inputSerializedData, i, z);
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
