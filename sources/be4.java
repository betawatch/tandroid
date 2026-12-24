// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setMainProfileTab;
import org.telegram.tlgen.TLMethod_channels_setMainProfileTab;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ be4(Object obj, int i, boolean z, byte b) {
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
                ke4 ke4Var = (ke4) obj;
                nf3 nf3Var = ke4Var.Q;
                byte b2 = ke4Var.a[i2].a.b;
                pl U = nf3Var.U();
                nf3Var.V(U, 1033, new jf3(U, i2, b2, z));
                break;
            case 1:
                d61 b0 = d61.b0((go4) obj);
                if (z) {
                    G = xo6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = xo6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                w51 I = b0.I(i, G, xo6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                pq7 pq7Var = (pq7) obj;
                int i3 = 0;
                while (i3 < pq7Var.L0.size()) {
                    if (((vp7) pq7Var.L0.get(i3)).a == i2) {
                        pq7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                pq7Var.M0 = null;
                pq7Var.N0.clear();
                pq7Var.getNotificationCenter().k(j38.P2, new Object[0]);
                if (z) {
                    pq7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((eqa) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 4:
                a2b a2bVar = ((zza) obj).a;
                e eVar = a2bVar.k1;
                if (eVar != null) {
                    if (z) {
                        TLMethod_channels_setMainProfileTab tLMethod_channels_setMainProfileTab = new TLMethod_channels_setMainProfileTab();
                        tLMethod_channels_setMainProfileTab.tab = a2b.Z(i2, true);
                        tLMethod_channels_setMainProfileTab.channel = eVar.getMessagesController().i1(a2bVar.W0.id);
                        TLRPC.ChatFull chatFull = a2bVar.W0;
                        chatFull.flags2 |= TLObject.FLAG_22;
                        chatFull.main_tab = tLMethod_channels_setMainProfileTab.tab;
                        tLMethod_account_setMainProfileTab = tLMethod_channels_setMainProfileTab;
                    } else {
                        TLMethod_account_setMainProfileTab tLMethod_account_setMainProfileTab2 = new TLMethod_account_setMainProfileTab();
                        TLRPC.ProfileTab Z = a2b.Z(i2, true);
                        tLMethod_account_setMainProfileTab2.tab = Z;
                        TLRPC.UserFull userFull = a2bVar.X0;
                        tLMethod_account_setMainProfileTab = tLMethod_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= TLObject.FLAG_20;
                            userFull.main_tab = Z;
                            eVar.getMessagesStorage().p2(a2bVar.X0, true);
                            tLMethod_account_setMainProfileTab = tLMethod_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tLMethod_account_setMainProfileTab, null);
                    a2bVar.S1(true);
                    break;
                }
                break;
            default:
                ygb ygbVar = (ygb) obj;
                if (z) {
                    ygbVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) ygbVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ be4(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
