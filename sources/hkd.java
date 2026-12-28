// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hkd extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ hkd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        y2d y2dVar;
        a3d a3dVar;
        e3d e3dVar;
        o3d o3dVar;
        t4d t4dVar;
        jcd jcdVar;
        switch (this.a) {
            case 0:
                return u4d.a(inputSerializedData, i, z);
            case 1:
                return (kpb) TLObject.TLdeserialize("accountDaysTTL", -1194283041 != i ? null : new kpb(), inputSerializedData, i, z);
            case 2:
                if (1275039392 != i) {
                    y2dVar = null;
                } else {
                    y2dVar = new y2d();
                    y2dVar.authorizations = new ArrayList<>();
                }
                return (y2d) TLObject.TLdeserialize("account.authorizations", y2dVar, inputSerializedData, i, z);
            case 3:
                return (z2d) TLObject.TLdeserialize("account.autoDownloadSettings", 1674235686 != i ? null : new z2d(), inputSerializedData, i, z);
            case 4:
                if (-331111727 != i) {
                    a3dVar = null;
                } else {
                    a3dVar = new a3d();
                    a3dVar.links = new ArrayList<>();
                    a3dVar.chats = new ArrayList<>();
                    a3dVar.users = new ArrayList<>();
                }
                return (a3d) TLObject.TLdeserialize("account.businessChatLinks", a3dVar, inputSerializedData, i, z);
            case 5:
                if (400029819 != i) {
                    e3dVar = null;
                } else {
                    e3dVar = new e3d();
                    e3dVar.connected_bots = new ArrayList<>();
                    e3dVar.users = new ArrayList<>();
                }
                return (e3d) TLObject.TLdeserialize("account.connectedBots", e3dVar, inputSerializedData, i, z);
            case 6:
                return (f3d) TLObject.TLdeserialize("account.contentSettings", 1474462241 != i ? null : new f3d(), inputSerializedData, i, z);
            case 7:
                return x0c.a(inputSerializedData, i, z);
            case 8:
                if (-119494116 != i) {
                    o3dVar = null;
                } else {
                    o3dVar = new o3d();
                    o3dVar.passkeys = new ArrayList<>();
                }
                return (o3d) TLObject.TLdeserialize("account.passkeys", o3dVar, inputSerializedData, i, z);
            case 9:
                return (dlc) TLObject.TLdeserialize("reactionsNotifySettings", 1910827608 != i ? null : new dlc(), inputSerializedData, i, z);
            case 10:
                return ezc.a(inputSerializedData, i, z);
            case 11:
                if (-313079300 != i) {
                    t4dVar = null;
                } else {
                    t4dVar = new t4d();
                    t4dVar.authorizations = new ArrayList<>();
                    t4dVar.users = new ArrayList<>();
                }
                return (t4d) TLObject.TLdeserialize("account.webAuthorizations", t4dVar, inputSerializedData, i, z);
            case 12:
                return (n3d) TLObject.TLdeserialize("account.passkeyRegistrationOptions", -513057567 != i ? null : new n3d(), inputSerializedData, i, z);
            case 13:
                return (k4d) TLObject.TLdeserialize("account.simBindNonce", -531519848 != i ? null : new k4d(), inputSerializedData, i, z);
            case 14:
                return (v3d) TLObject.TLdeserialize("account.ResetPasswordResult", i != -478701471 ? i != -383330754 ? i != -370148227 ? null : new y3d() : new x3d() : new w3d(), inputSerializedData, i, z);
            case 15:
                return e5d.a(inputSerializedData, i, z);
            case 16:
                return (o5d) TLObject.TLdeserialize("auth.loggedOut", -1012759713 != i ? null : new o5d(), inputSerializedData, i, z);
            case 17:
                return (q5d) TLObject.TLdeserialize("auth.passwordRecovery", 326715557 != i ? null : new q5d(), inputSerializedData, i, z);
            case 18:
                return uad.a(inputSerializedData, i, z);
            case 19:
                if (-1456996667 != i) {
                    jcdVar = null;
                } else {
                    jcdVar = new jcd();
                    jcdVar.dates = new ArrayList<>();
                    jcdVar.chats = new ArrayList<>();
                    jcdVar.users = new ArrayList<>();
                }
                return (jcd) TLObject.TLdeserialize("messages.inactiveChats", jcdVar, inputSerializedData, i, z);
            case 20:
                return uad.a(inputSerializedData, i, z);
            case 21:
                return (b0c) TLObject.TLdeserialize("exportedContactToken", 1103040667 != i ? null : new b0c(), inputSerializedData, i, z);
            case 22:
                return (f7d) TLObject.TLdeserialize("contacts.contactBirthdays", 290452237 != i ? null : new f7d(), inputSerializedData, i, z);
            case 23:
                return m0c.a(inputSerializedData, i, z);
            case 24:
                return (y8d) TLObject.TLdeserialize("help.inviteText", 415997816 != i ? null : new y8d(), inputSerializedData, i, z);
            case 25:
                return (ogc) TLObject.TLdeserialize("nearestDc", -1910892683 != i ? null : new ogc(), inputSerializedData, i, z);
            case 26:
                return j9d.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return (n9d) TLObject.TLdeserialize("help.support", 398898678 != i ? null : new n9d(), inputSerializedData, i, z);
            case 28:
                return (p9d) TLObject.TLdeserialize("help.TermsOfServiceUpdate", i != -483352705 ? i != 686618977 ? null : new q9d() : new r9d(), inputSerializedData, i, z);
            default:
                return ezc.a(inputSerializedData, i, z);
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
                return "help.getPromoData";
            case 27:
                return "help.getSupport";
            case 28:
                return "help.getTermsOfServiceUpdate";
            default:
                return "messages.getAllDrafts";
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
                outputSerializedData.writeInt32(-1063816159);
                break;
            case 27:
                outputSerializedData.writeInt32(-1663104819);
                break;
            case 28:
                outputSerializedData.writeInt32(749019089);
                break;
            default:
                outputSerializedData.writeInt32(1782549861);
                break;
        }
    }
}
