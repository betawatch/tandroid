// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ewd extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ ewd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        udd uddVar;
        wdd wddVar;
        aed aedVar;
        ked kedVar;
        pfd pfdVar;
        knd kndVar;
        ikd ikdVar;
        switch (this.a) {
            case 0:
                return qfd.a(inputSerializedData, i, z);
            case 1:
                return (hkb) TLObject.TLdeserialize("accountDaysTTL", -1194283041 != i ? null : new hkb(), inputSerializedData, i, z);
            case 2:
                if (1275039392 != i) {
                    uddVar = null;
                } else {
                    uddVar = new udd();
                    uddVar.authorizations = new ArrayList<>();
                }
                return (udd) TLObject.TLdeserialize("account.authorizations", uddVar, inputSerializedData, i, z);
            case 3:
                return (vdd) TLObject.TLdeserialize("account.autoDownloadSettings", 1674235686 != i ? null : new vdd(), inputSerializedData, i, z);
            case 4:
                if (-331111727 != i) {
                    wddVar = null;
                } else {
                    wddVar = new wdd();
                    wddVar.links = new ArrayList<>();
                    wddVar.chats = new ArrayList<>();
                    wddVar.users = new ArrayList<>();
                }
                return (wdd) TLObject.TLdeserialize("account.businessChatLinks", wddVar, inputSerializedData, i, z);
            case 5:
                if (400029819 != i) {
                    aedVar = null;
                } else {
                    aedVar = new aed();
                    aedVar.connected_bots = new ArrayList<>();
                    aedVar.users = new ArrayList<>();
                }
                return (aed) TLObject.TLdeserialize("account.connectedBots", aedVar, inputSerializedData, i, z);
            case 6:
                return (bed) TLObject.TLdeserialize("account.contentSettings", 1474462241 != i ? null : new bed(), inputSerializedData, i, z);
            case 7:
                return qyb.a(inputSerializedData, i, z);
            case 8:
                if (-119494116 != i) {
                    kedVar = null;
                } else {
                    kedVar = new ked();
                    kedVar.passkeys = new ArrayList<>();
                }
                return (ked) TLObject.TLdeserialize("account.passkeys", kedVar, inputSerializedData, i, z);
            case 9:
                return (yqc) TLObject.TLdeserialize("reactionsNotifySettings", 1910827608 != i ? null : new yqc(), inputSerializedData, i, z);
            case 10:
                return g8d.a(inputSerializedData, i, z);
            case 11:
                if (-313079300 != i) {
                    pfdVar = null;
                } else {
                    pfdVar = new pfd();
                    pfdVar.authorizations = new ArrayList<>();
                    pfdVar.users = new ArrayList<>();
                }
                return (pfd) TLObject.TLdeserialize("account.webAuthorizations", pfdVar, inputSerializedData, i, z);
            case 12:
                return (jed) TLObject.TLdeserialize("account.passkeyRegistrationOptions", -513057567 != i ? null : new jed(), inputSerializedData, i, z);
            case 13:
                return (gfd) TLObject.TLdeserialize("account.simBindNonce", -531519848 != i ? null : new gfd(), inputSerializedData, i, z);
            case 14:
                return (red) TLObject.TLdeserialize("account.ResetPasswordResult", i != -478701471 ? i != -383330754 ? i != -370148227 ? null : new ued() : new ted() : new sed(), inputSerializedData, i, z);
            case 15:
                return agd.a(inputSerializedData, i, z);
            case 16:
                return (kgd) TLObject.TLdeserialize("auth.loggedOut", -1012759713 != i ? null : new kgd(), inputSerializedData, i, z);
            case 17:
                return (mgd) TLObject.TLdeserialize("auth.passwordRecovery", 326715557 != i ? null : new mgd(), inputSerializedData, i, z);
            case 18:
                return vld.a(inputSerializedData, i, z);
            case 19:
                if (-1456996667 != i) {
                    kndVar = null;
                } else {
                    kndVar = new knd();
                    kndVar.dates = new ArrayList<>();
                    kndVar.chats = new ArrayList<>();
                    kndVar.users = new ArrayList<>();
                }
                return (knd) TLObject.TLdeserialize("messages.inactiveChats", kndVar, inputSerializedData, i, z);
            case 20:
                return vld.a(inputSerializedData, i, z);
            case 21:
                return (pxb) TLObject.TLdeserialize("exportedContactToken", 1103040667 != i ? null : new pxb(), inputSerializedData, i, z);
            case 22:
                return (bid) TLObject.TLdeserialize("contacts.contactBirthdays", 290452237 != i ? null : new bid(), inputSerializedData, i, z);
            case 23:
                return ayb.a(inputSerializedData, i, z);
            case 24:
                return (vjd) TLObject.TLdeserialize("help.inviteText", 415997816 != i ? null : new vjd(), inputSerializedData, i, z);
            case 25:
                return (ejc) TLObject.TLdeserialize("nearestDc", -1910892683 != i ? null : new ejc(), inputSerializedData, i, z);
            case 26:
                return gkd.TLdeserialize(inputSerializedData, i, z);
            case 27:
                if (i != -1942390465) {
                    ikdVar = i != -1728664459 ? i != 145021050 ? null : new jkd() : new kkd();
                } else {
                    lkd lkdVar = new lkd();
                    lkdVar.pending_suggestions = new ArrayList<>();
                    lkdVar.dismissed_suggestions = new ArrayList<>();
                    ikdVar = lkdVar;
                }
                return (ikd) TLObject.TLdeserialize("help.PromoData", ikdVar, inputSerializedData, i, z);
            case 28:
                return (nkd) TLObject.TLdeserialize("help.support", 398898678 != i ? null : new nkd(), inputSerializedData, i, z);
            default:
                return (pkd) TLObject.TLdeserialize("help.TermsOfServiceUpdate", i != -483352705 ? i != 686618977 ? null : new qkd() : new rkd(), inputSerializedData, i, z);
        }
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "account.deleteWebBrowserSettingsExceptions";
            case 1:
                return "account.getAccountTTL";
            case 2:
                return "account.getAuthorizations";
            case 3:
                return "account.getAutoDownloadSettings";
            case 4:
                return "account.getBusinessChatLinks";
            case 5:
                return "account.getConnectedBots";
            case 6:
                return "account.getContentSettings";
            case 7:
                return "account.getGlobalPrivacySettings";
            case 8:
                return "account.getPasskeys";
            case 9:
                return "account.getReactionsNotifySettings";
            case 10:
                return "account.getSimBindState";
            case 11:
                return "account.getWebAuthorizations";
            case 12:
                return "account.initPasskeyRegistration";
            case 13:
                return "account.requestSimBindNative";
            case 14:
                return "account.resetPassword";
            case 15:
                return "agent.getSettings";
            case 16:
                return "auth.logOut";
            case 17:
                return "auth.requestPasswordRecovery";
            case 18:
                return "channels.getGroupsForDiscussion";
            case 19:
                return "channels.getInactiveChannels";
            case 20:
                return "communities.getJoinedCommunities";
            case 21:
                return "contacts.exportContactToken";
            case 22:
                return "contacts.getBirthdays";
            case 23:
                return "feed.getSettings";
            case 24:
                return "help.getInviteText";
            case 25:
                return "help.getNearestDc";
            case 26:
                return "help.getPremiumPromo";
            case 27:
                return "help.getPromoData";
            case 28:
                return "help.getSupport";
            default:
                return "help.getTermsOfServiceUpdate";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-2036304291);
                break;
            case 1:
                outputSerializedData.writeInt32(150761757);
                break;
            case 2:
                outputSerializedData.writeInt32(-484392616);
                break;
            case 3:
                outputSerializedData.writeInt32(1457130303);
                break;
            case 4:
                outputSerializedData.writeInt32(1869667809);
                break;
            case 5:
                outputSerializedData.writeInt32(1319421967);
                break;
            case 6:
                outputSerializedData.writeInt32(-1952756306);
                break;
            case 7:
                outputSerializedData.writeInt32(-349483786);
                break;
            case 8:
                outputSerializedData.writeInt32(-367063982);
                break;
            case 9:
                outputSerializedData.writeInt32(115172684);
                break;
            case 10:
                outputSerializedData.writeInt32(1317694125);
                break;
            case 11:
                outputSerializedData.writeInt32(405695855);
                break;
            case 12:
                outputSerializedData.writeInt32(1117079528);
                break;
            case 13:
                outputSerializedData.writeInt32(1351613444);
                break;
            case 14:
                outputSerializedData.writeInt32(-1828139493);
                break;
            case 15:
                outputSerializedData.writeInt32(-82864297);
                break;
            case 16:
                outputSerializedData.writeInt32(1047706137);
                break;
            case 17:
                outputSerializedData.writeInt32(-661144474);
                break;
            case 18:
                outputSerializedData.writeInt32(-170208392);
                break;
            case 19:
                outputSerializedData.writeInt32(300429806);
                break;
            case 20:
                outputSerializedData.writeInt32(-1503401936);
                break;
            case 21:
                outputSerializedData.writeInt32(-127582169);
                break;
            case 22:
                outputSerializedData.writeInt32(-621959068);
                break;
            case 23:
                outputSerializedData.writeInt32(-935281209);
                break;
            case 24:
                outputSerializedData.writeInt32(1295590211);
                break;
            case 25:
                outputSerializedData.writeInt32(531836966);
                break;
            case 26:
                outputSerializedData.writeInt32(-1206152236);
                break;
            case 27:
                outputSerializedData.writeInt32(-1063816159);
                break;
            case 28:
                outputSerializedData.writeInt32(-1663104819);
                break;
            default:
                outputSerializedData.writeInt32(749019089);
                break;
        }
    }
}
