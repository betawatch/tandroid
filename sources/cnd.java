// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cnd extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ cnd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        s5d s5dVar;
        u5d u5dVar;
        y5d y5dVar;
        i6d i6dVar;
        n7d n7dVar;
        dfd dfdVar;
        switch (this.a) {
            case 0:
                return o7d.a(inputSerializedData, i, z);
            case 1:
                return (rrb) TLObject.TLdeserialize("accountDaysTTL", -1194283041 != i ? null : new rrb(), inputSerializedData, i, z);
            case 2:
                if (1275039392 != i) {
                    s5dVar = null;
                } else {
                    s5dVar = new s5d();
                    s5dVar.authorizations = new ArrayList<>();
                }
                return (s5d) TLObject.TLdeserialize("account.authorizations", s5dVar, inputSerializedData, i, z);
            case 3:
                return (t5d) TLObject.TLdeserialize("account.autoDownloadSettings", 1674235686 != i ? null : new t5d(), inputSerializedData, i, z);
            case 4:
                if (-331111727 != i) {
                    u5dVar = null;
                } else {
                    u5dVar = new u5d();
                    u5dVar.links = new ArrayList<>();
                    u5dVar.chats = new ArrayList<>();
                    u5dVar.users = new ArrayList<>();
                }
                return (u5d) TLObject.TLdeserialize("account.businessChatLinks", u5dVar, inputSerializedData, i, z);
            case 5:
                if (400029819 != i) {
                    y5dVar = null;
                } else {
                    y5dVar = new y5d();
                    y5dVar.connected_bots = new ArrayList<>();
                    y5dVar.users = new ArrayList<>();
                }
                return (y5d) TLObject.TLdeserialize("account.connectedBots", y5dVar, inputSerializedData, i, z);
            case 6:
                return (z5d) TLObject.TLdeserialize("account.contentSettings", 1474462241 != i ? null : new z5d(), inputSerializedData, i, z);
            case 7:
                return o3c.a(inputSerializedData, i, z);
            case 8:
                if (-119494116 != i) {
                    i6dVar = null;
                } else {
                    i6dVar = new i6d();
                    i6dVar.passkeys = new ArrayList<>();
                }
                return (i6d) TLObject.TLdeserialize("account.passkeys", i6dVar, inputSerializedData, i, z);
            case 9:
                return (vnc) TLObject.TLdeserialize("reactionsNotifySettings", 1910827608 != i ? null : new vnc(), inputSerializedData, i, z);
            case 10:
                return y1d.a(inputSerializedData, i, z);
            case 11:
                if (-313079300 != i) {
                    n7dVar = null;
                } else {
                    n7dVar = new n7d();
                    n7dVar.authorizations = new ArrayList<>();
                    n7dVar.users = new ArrayList<>();
                }
                return (n7d) TLObject.TLdeserialize("account.webAuthorizations", n7dVar, inputSerializedData, i, z);
            case 12:
                return (h6d) TLObject.TLdeserialize("account.passkeyRegistrationOptions", -513057567 != i ? null : new h6d(), inputSerializedData, i, z);
            case 13:
                return (e7d) TLObject.TLdeserialize("account.simBindNonce", -531519848 != i ? null : new e7d(), inputSerializedData, i, z);
            case 14:
                return (p6d) TLObject.TLdeserialize("account.ResetPasswordResult", i != -478701471 ? i != -383330754 ? i != -370148227 ? null : new s6d() : new r6d() : new q6d(), inputSerializedData, i, z);
            case 15:
                return y7d.a(inputSerializedData, i, z);
            case 16:
                return (i8d) TLObject.TLdeserialize("auth.loggedOut", -1012759713 != i ? null : new i8d(), inputSerializedData, i, z);
            case 17:
                return (k8d) TLObject.TLdeserialize("auth.passwordRecovery", 326715557 != i ? null : new k8d(), inputSerializedData, i, z);
            case 18:
                return odd.a(inputSerializedData, i, z);
            case 19:
                if (-1456996667 != i) {
                    dfdVar = null;
                } else {
                    dfdVar = new dfd();
                    dfdVar.dates = new ArrayList<>();
                    dfdVar.chats = new ArrayList<>();
                    dfdVar.users = new ArrayList<>();
                }
                return (dfd) TLObject.TLdeserialize("messages.inactiveChats", dfdVar, inputSerializedData, i, z);
            case 20:
                return odd.a(inputSerializedData, i, z);
            case 21:
                return (s2c) TLObject.TLdeserialize("exportedContactToken", 1103040667 != i ? null : new s2c(), inputSerializedData, i, z);
            case 22:
                return (z9d) TLObject.TLdeserialize("contacts.contactBirthdays", 290452237 != i ? null : new z9d(), inputSerializedData, i, z);
            case 23:
                return d3c.a(inputSerializedData, i, z);
            case 24:
                return (sbd) TLObject.TLdeserialize("help.inviteText", 415997816 != i ? null : new sbd(), inputSerializedData, i, z);
            case 25:
                return (gjc) TLObject.TLdeserialize("nearestDc", -1910892683 != i ? null : new gjc(), inputSerializedData, i, z);
            case 26:
                return dcd.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return (hcd) TLObject.TLdeserialize("help.support", 398898678 != i ? null : new hcd(), inputSerializedData, i, z);
            case 28:
                return (jcd) TLObject.TLdeserialize("help.TermsOfServiceUpdate", i != -483352705 ? i != 686618977 ? null : new kcd() : new lcd(), inputSerializedData, i, z);
            default:
                return y1d.a(inputSerializedData, i, z);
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
