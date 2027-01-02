// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ih0 {
    protected final int currentAccount;
    private l5 parentAccountInstance;

    public ih0(int i) {
        this.parentAccountInstance = l5.a(i);
        this.currentAccount = i;
    }

    public final l5 getAccountInstance() {
        return this.parentAccountInstance;
    }

    public final us getAppGlobalConfig() {
        return getMessagesController().r4;
    }

    public final r98 getColorPalette() {
        return r98.e(this.parentAccountInstance.a);
    }

    public final ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(this.parentAccountInstance.a);
    }

    public final wu2 getContactsController() {
        return wu2.r(this.parentAccountInstance.a);
    }

    public final cr3 getDownloadController() {
        return cr3.q(this.parentAccountInstance.a);
    }

    public final sc4 getFileLoader() {
        return sc4.I(this.parentAccountInstance.a);
    }

    public final ud4 getFileRefController() {
        return ud4.n(this.parentAccountInstance.a);
    }

    public final df6 getLocationController() {
        return df6.f(this.parentAccountInstance.a);
    }

    public final ut6 getMediaDataController() {
        return ut6.e0(this.parentAccountInstance.a);
    }

    public final b27 getMemberRequestsController() {
        return b27.a(this.parentAccountInstance.a);
    }

    public final rd7 getMessagesController() {
        return rd7.w1(this.parentAccountInstance.a);
    }

    public final hg7 getMessagesStorage() {
        return hg7.c0(this.parentAccountInstance.a);
    }

    public final jq7 getNotificationCenter() {
        return jq7.f(this.parentAccountInstance.a);
    }

    public final is7 getNotificationsController() {
        return is7.o(this.parentAccountInstance.a);
    }

    public final jx9 getSecretChatHelper() {
        return jx9.i(this.parentAccountInstance.a);
    }

    public final u6a getSendMessagesHelper() {
        return u6a.B(this.parentAccountInstance.a);
    }

    public final vza getStatsController() {
        return vza.c(this.parentAccountInstance.a);
    }

    public final yhf getUserConfig() {
        return yhf.h(this.parentAccountInstance.a);
    }
}
