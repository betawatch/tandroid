// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setMainProfileTab;
import org.telegram.tlgen.TLMethod_channels_setMainProfileTab;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p94 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p94(Object obj, int i, boolean z, byte b) {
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
        TLMethod_account_setMainProfileTab tLMethod_account_setMainProfileTab;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                y94 y94Var = (y94) obj;
                uc3 uc3Var = y94Var.N;
                byte b2 = y94Var.a[i2].a.b;
                ok U = uc3Var.U();
                uc3Var.V(U, 1033, new vw2(U, i2, b2, z));
                break;
            case 1:
                j41 b0 = j41.b0((kj4) obj);
                if (z) {
                    G = wi6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = wi6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                b41 I = b0.I(i, G, wi6.M0(2131750619, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                pk7 pk7Var = (pk7) obj;
                int i3 = 0;
                while (i3 < pk7Var.I0.size()) {
                    if (((vj7) pk7Var.I0.get(i3)).a == i2) {
                        pk7Var.I0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                pk7Var.J0 = null;
                pk7Var.K0.clear();
                pk7Var.getNotificationCenter().k(xw7.P2, new Object[0]);
                if (z) {
                    pk7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((pia) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 4:
                kua kuaVar = ((isa) obj).a;
                e eVar = kuaVar.h1;
                if (eVar != null) {
                    if (z) {
                        TLMethod_channels_setMainProfileTab tLMethod_channels_setMainProfileTab = new TLMethod_channels_setMainProfileTab();
                        tLMethod_channels_setMainProfileTab.tab = kua.Z(i2, true);
                        tLMethod_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(kuaVar.T0.id);
                        TLRPC.ChatFull chatFull = kuaVar.T0;
                        chatFull.flags2 |= TLObject.FLAG_22;
                        chatFull.main_tab = tLMethod_channels_setMainProfileTab.tab;
                        tLMethod_account_setMainProfileTab = tLMethod_channels_setMainProfileTab;
                    } else {
                        TLMethod_account_setMainProfileTab tLMethod_account_setMainProfileTab2 = new TLMethod_account_setMainProfileTab();
                        TLRPC.ProfileTab Z = kua.Z(i2, true);
                        tLMethod_account_setMainProfileTab2.tab = Z;
                        TLRPC.UserFull userFull = kuaVar.U0;
                        tLMethod_account_setMainProfileTab = tLMethod_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= TLObject.FLAG_20;
                            userFull.main_tab = Z;
                            eVar.getMessagesStorage().p2(kuaVar.U0, true);
                            tLMethod_account_setMainProfileTab = tLMethod_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tLMethod_account_setMainProfileTab, null);
                    kuaVar.S1(true);
                    break;
                }
                break;
            default:
                a9b a9bVar = (a9b) obj;
                if (z) {
                    a9bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) a9bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ p94(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
