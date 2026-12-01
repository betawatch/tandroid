// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class bg0 {
    protected final int currentAccount;
    private k5 parentAccountInstance;

    public bg0(int i) {
        this.parentAccountInstance = k5.a(i);
        this.currentAccount = i;
    }

    public final k5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final fr getAppGlobalConfig() {
        return getMessagesController().l4;
    }

    public final kb8 getColorPalette() {
        return kb8.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final pw2 getContactsController() {
        return pw2.r(this.parentAccountInstance.a);
    }

    public final sr3 getDownloadController() {
        return sr3.q(this.parentAccountInstance.a);
    }

    public final ud4 getFileLoader() {
        return ud4.H(this.parentAccountInstance.a);
    }

    public final ue4 getFileRefController() {
        return ue4.n(this.parentAccountInstance.a);
    }

    public final og6 getLocationController() {
        return og6.f(this.parentAccountInstance.a);
    }

    public final nv6 getMediaDataController() {
        return nv6.d0(this.parentAccountInstance.a);
    }

    public final y37 getMemberRequestsController() {
        return y37.a(this.parentAccountInstance.a);
    }

    public final fg7 getMessagesController() {
        return fg7.s1(this.parentAccountInstance.a);
    }

    public final vi7 getMessagesStorage() {
        return vi7.a0(this.parentAccountInstance.a);
    }

    public final or7 getNotificationCenter() {
        return or7.f(this.parentAccountInstance.a);
    }

    public final pt7 getNotificationsController() {
        return pt7.n(this.parentAccountInstance.a);
    }

    public final r2a getSecretChatHelper() {
        return r2a.i(this.parentAccountInstance.a);
    }

    public final oca getSendMessagesHelper() {
        return oca.B(this.parentAccountInstance.a);
    }

    public final a7b getStatsController() {
        return a7b.c(this.parentAccountInstance.a);
    }

    public final dgc getUserConfig() {
        return dgc.h(this.parentAccountInstance.a);
    }
}
