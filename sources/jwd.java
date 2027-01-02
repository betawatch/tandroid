// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jwd extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ jwd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        xdd xddVar;
        zdd zddVar;
        ded dedVar;
        ned nedVar;
        sfd sfdVar;
        pnd pndVar;
        mkd mkdVar;
        switch (this.a) {
            case 0:
                return tfd.a(inputSerializedData, i, z);
            case 1:
                return (zeb) TLObject.TLdeserialize("accountDaysTTL", -1194283041 != i ? null : new zeb(), inputSerializedData, i, z);
            case 2:
                if (1275039392 != i) {
                    xddVar = null;
                } else {
                    xddVar = new xdd();
                    xddVar.authorizations = new ArrayList<>();
                }
                return (xdd) TLObject.TLdeserialize("account.authorizations", xddVar, inputSerializedData, i, z);
            case 3:
                return (ydd) TLObject.TLdeserialize("account.autoDownloadSettings", 1674235686 != i ? null : new ydd(), inputSerializedData, i, z);
            case 4:
                if (-331111727 != i) {
                    zddVar = null;
                } else {
                    zddVar = new zdd();
                    zddVar.links = new ArrayList<>();
                    zddVar.chats = new ArrayList<>();
                    zddVar.users = new ArrayList<>();
                }
                return (zdd) TLObject.TLdeserialize("account.businessChatLinks", zddVar, inputSerializedData, i, z);
            case 5:
                if (400029819 != i) {
                    dedVar = null;
                } else {
                    dedVar = new ded();
                    dedVar.connected_bots = new ArrayList<>();
                    dedVar.users = new ArrayList<>();
                }
                return (ded) TLObject.TLdeserialize("account.connectedBots", dedVar, inputSerializedData, i, z);
            case 6:
                return (eed) TLObject.TLdeserialize("account.contentSettings", 1474462241 != i ? null : new eed(), inputSerializedData, i, z);
            case 7:
                return iwb.a(inputSerializedData, i, z);
            case 8:
                if (-119494116 != i) {
                    nedVar = null;
                } else {
                    nedVar = new ned();
                    nedVar.passkeys = new ArrayList<>();
                }
                return (ned) TLObject.TLdeserialize("account.passkeys", nedVar, inputSerializedData, i, z);
            case 9:
                return (hqc) TLObject.TLdeserialize("reactionsNotifySettings", 1910827608 != i ? null : new hqc(), inputSerializedData, i, z);
            case 10:
                return k8d.a(inputSerializedData, i, z);
            case 11:
                if (-313079300 != i) {
                    sfdVar = null;
                } else {
                    sfdVar = new sfd();
                    sfdVar.authorizations = new ArrayList<>();
                    sfdVar.users = new ArrayList<>();
                }
                return (sfd) TLObject.TLdeserialize("account.webAuthorizations", sfdVar, inputSerializedData, i, z);
            case 12:
                return (med) TLObject.TLdeserialize("account.passkeyRegistrationOptions", -513057567 != i ? null : new med(), inputSerializedData, i, z);
            case 13:
                return (jfd) TLObject.TLdeserialize("account.simBindNonce", -531519848 != i ? null : new jfd(), inputSerializedData, i, z);
            case 14:
                return (ued) TLObject.TLdeserialize("account.ResetPasswordResult", i != -478701471 ? i != -383330754 ? i != -370148227 ? null : new xed() : new wed() : new ved(), inputSerializedData, i, z);
            case 15:
                return dgd.a(inputSerializedData, i, z);
            case 16:
                return (ngd) TLObject.TLdeserialize("auth.loggedOut", -1012759713 != i ? null : new ngd(), inputSerializedData, i, z);
            case 17:
                return (pgd) TLObject.TLdeserialize("auth.passwordRecovery", 326715557 != i ? null : new pgd(), inputSerializedData, i, z);
            case 18:
                return zld.a(inputSerializedData, i, z);
            case 19:
                if (-1456996667 != i) {
                    pndVar = null;
                } else {
                    pndVar = new pnd();
                    pndVar.dates = new ArrayList<>();
                    pndVar.chats = new ArrayList<>();
                    pndVar.users = new ArrayList<>();
                }
                return (pnd) TLObject.TLdeserialize("messages.inactiveChats", pndVar, inputSerializedData, i, z);
            case 20:
                return zld.a(inputSerializedData, i, z);
            case 21:
                return (ivb) TLObject.TLdeserialize("exportedContactToken", 1103040667 != i ? null : new ivb(), inputSerializedData, i, z);
            case 22:
                return (fid) TLObject.TLdeserialize("contacts.contactBirthdays", 290452237 != i ? null : new fid(), inputSerializedData, i, z);
            case 23:
                return svb.a(inputSerializedData, i, z);
            case 24:
                return (zjd) TLObject.TLdeserialize("help.inviteText", 415997816 != i ? null : new zjd(), inputSerializedData, i, z);
            case 25:
                return (whc) TLObject.TLdeserialize("nearestDc", -1910892683 != i ? null : new whc(), inputSerializedData, i, z);
            case 26:
                return kkd.TLdeserialize(inputSerializedData, i, z);
            case 27:
                if (i != -1942390465) {
                    mkdVar = i != -1728664459 ? i != 145021050 ? null : new nkd() : new okd();
                } else {
                    pkd pkdVar = new pkd();
                    pkdVar.pending_suggestions = new ArrayList<>();
                    pkdVar.dismissed_suggestions = new ArrayList<>();
                    mkdVar = pkdVar;
                }
                return (mkd) TLObject.TLdeserialize("help.PromoData", mkdVar, inputSerializedData, i, z);
            case 28:
                return (rkd) TLObject.TLdeserialize("help.support", 398898678 != i ? null : new rkd(), inputSerializedData, i, z);
            default:
                return (tkd) TLObject.TLdeserialize("help.TermsOfServiceUpdate", i != -483352705 ? i != 686618977 ? null : new ukd() : new vkd(), inputSerializedData, i, z);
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
