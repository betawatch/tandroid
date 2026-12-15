// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class r94 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r94(Object obj, int i, boolean z, byte b) {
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
                aa4 aa4Var = (aa4) obj;
                zc3 zc3Var = aa4Var.N;
                byte b2 = aa4Var.a[i2].a.b;
                ok U = zc3Var.U();
                zc3Var.V(U, 1033, new yw2(U, i2, b2, z));
                break;
            case 1:
                m41 b0 = m41.b0((mj4) obj);
                if (z) {
                    G = hi6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = hi6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                e41 I = b0.I(i, G, hi6.M0(2131750622, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                lj7 lj7Var = (lj7) obj;
                int i3 = 0;
                while (i3 < lj7Var.I0.size()) {
                    if (((qi7) lj7Var.I0.get(i3)).a == i2) {
                        lj7Var.I0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                lj7Var.J0 = null;
                lj7Var.K0.clear();
                lj7Var.getNotificationCenter().k(rv7.P2, new Object[0]);
                if (z) {
                    lj7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((qga) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 4:
                qsa qsaVar = ((nqa) obj).a;
                e eVar = qsaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = qsa.a0(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(qsaVar.g1.id);
                        TLRPC.ChatFull chatFull = qsaVar.g1;
                        chatFull.flags2 |= TLObject.FLAG_22;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab a0 = qsa.a0(i2, true);
                        tL_account_setMainProfileTab2.tab = a0;
                        TLRPC.UserFull userFull = qsaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= TLObject.FLAG_20;
                            userFull.main_tab = a0;
                            eVar.getMessagesStorage().p2(qsaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    qsaVar.S1(true);
                    break;
                }
                break;
            default:
                d7b d7bVar = (d7b) obj;
                if (z) {
                    d7bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) d7bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ r94(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
