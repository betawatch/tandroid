// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class b94 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b94(Object obj, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String G;
        int i;
        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                k94 k94Var = (k94) obj;
                lc3 lc3Var = k94Var.N;
                byte b2 = k94Var.a[i2].a.b;
                nk U = lc3Var.U();
                lc3Var.V(U, 1033, new lw2(U, i2, b2, z));
                break;
            case 1:
                m41 b0 = m41.b0((yi4) obj);
                if (z) {
                    G = jh6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = jh6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                e41 I = b0.I(i, G, jh6.M0(2131750622, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                li7 li7Var = (li7) obj;
                int i3 = 0;
                while (i3 < li7Var.I0.size()) {
                    if (((qh7) li7Var.I0.get(i3)).a == i2) {
                        li7Var.I0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                li7Var.J0 = null;
                li7Var.K0.clear();
                li7Var.getNotificationCenter().k(ru7.P2, new Object[0]);
                if (z) {
                    li7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((ifa) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 4:
                era eraVar = ((bpa) obj).a;
                e eVar = eraVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = era.a0(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(eraVar.g1.id);
                        TLRPC.ChatFull chatFull = eraVar.g1;
                        chatFull.flags2 |= TLObject.FLAG_22;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab a0 = era.a0(i2, true);
                        tL_account_setMainProfileTab2.tab = a0;
                        TLRPC.UserFull userFull = eraVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= TLObject.FLAG_20;
                            userFull.main_tab = a0;
                            eVar.getMessagesStorage().m2(eraVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    eraVar.S1(true);
                    break;
                }
                break;
            default:
                o5b o5bVar = (o5b) obj;
                if (z) {
                    o5bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) o5bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ b94(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
