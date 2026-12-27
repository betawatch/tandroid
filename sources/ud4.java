// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ud4(Object obj, int i, boolean z, byte b) {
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
        kuc kucVar;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                de4 de4Var = (de4) obj;
                ff3 ff3Var = de4Var.Q;
                byte b2 = de4Var.a[i2].a.b;
                nl U = ff3Var.U();
                ff3Var.V(U, 1033, new bf3(U, i2, b2, z));
                break;
            case 1:
                x51 b0 = x51.b0((zn4) obj);
                if (z) {
                    G = qo6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = qo6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                q51 I = b0.I(i, G, qo6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                kq7 kq7Var = (kq7) obj;
                int i3 = 0;
                while (i3 < kq7Var.L0.size()) {
                    if (((qp7) kq7Var.L0.get(i3)).a == i2) {
                        kq7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                kq7Var.M0 = null;
                kq7Var.N0.clear();
                kq7Var.getNotificationCenter().k(e38.P2, new Object[0]);
                if (z) {
                    kq7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                ju9 ju9Var = (ju9) obj;
                if (i2 == ju9Var.C) {
                    ju9Var.z = false;
                    ju9Var.q(z);
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((wpa) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 5:
                s1b s1bVar = ((qza) obj).a;
                e eVar = s1bVar.k1;
                if (eVar != null) {
                    if (z) {
                        lzc lzcVar = new lzc();
                        lzcVar.tab = s1b.Z(i2, true);
                        lzcVar.channel = eVar.getMessagesController().j1(s1bVar.W0.id);
                        TLRPC.ChatFull chatFull = s1bVar.W0;
                        chatFull.flags2 |= TLObject.FLAG_22;
                        chatFull.main_tab = lzcVar.tab;
                        kucVar = lzcVar;
                    } else {
                        kuc kucVar2 = new kuc();
                        e7c Z = s1b.Z(i2, true);
                        kucVar2.tab = Z;
                        TLRPC.UserFull userFull = s1bVar.X0;
                        kucVar = kucVar2;
                        if (userFull != null) {
                            userFull.flags2 |= TLObject.FLAG_20;
                            userFull.main_tab = Z;
                            eVar.getMessagesStorage().q2(s1bVar.X0, true);
                            kucVar = kucVar2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(kucVar, null);
                    s1bVar.S1(true);
                    break;
                }
                break;
            default:
                sgb sgbVar = (sgb) obj;
                if (z) {
                    sgbVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) sgbVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ud4(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
