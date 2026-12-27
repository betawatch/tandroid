// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ii0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public ii0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final ft getAppGlobalConfig() {
        return getMessagesController().r4;
    }

    public final rm8 getColorPalette() {
        return rm8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final a03 getContactsController() {
        return a03.r(this.parentAccountInstance.a);
    }

    public final bx3 getDownloadController() {
        return bx3.q(this.parentAccountInstance.a);
    }

    public final gk4 getFileLoader() {
        return gk4.I(this.parentAccountInstance.a);
    }

    public final il4 getFileRefController() {
        return il4.n(this.parentAccountInstance.a);
    }

    public final jq6 getLocationController() {
        return jq6.f(this.parentAccountInstance.a);
    }

    public final c57 getMediaDataController() {
        return c57.e0(this.parentAccountInstance.a);
    }

    public final jd7 getMemberRequestsController() {
        return jd7.a(this.parentAccountInstance.a);
    }

    public final wp7 getMessagesController() {
        return wp7.w1(this.parentAccountInstance.a);
    }

    public final ms7 getMessagesStorage() {
        return ms7.b0(this.parentAccountInstance.a);
    }

    public final q28 getNotificationCenter() {
        return q28.f(this.parentAccountInstance.a);
    }

    public final o48 getNotificationsController() {
        return o48.n(this.parentAccountInstance.a);
    }

    public final uea getSecretChatHelper() {
        return uea.i(this.parentAccountInstance.a);
    }

    public final xoa getSendMessagesHelper() {
        return xoa.B(this.parentAccountInstance.a);
    }

    public final jkb getStatsController() {
        return jkb.c(this.parentAccountInstance.a);
    }

    public final aee getUserConfig() {
        return aee.h(this.parentAccountInstance.a);
    }
}
