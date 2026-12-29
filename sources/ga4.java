// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ga4(Object obj, int i, boolean z, byte b) {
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
        kpd kpdVar;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                pa4 pa4Var = (pa4) obj;
                jc3 jc3Var = pa4Var.Q;
                byte b2 = pa4Var.a[i2].a.b;
                al U = jc3Var.U();
                jc3Var.V(U, 1033, new fc3(U, i2, b2, z));
                break;
            case 1:
                v41 b0 = v41.b0((ik4) obj);
                if (z) {
                    G = fj6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = fj6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                o41 I = b0.I(i, G, fj6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                mk7 mk7Var = (mk7) obj;
                int i3 = 0;
                while (i3 < mk7Var.L0.size()) {
                    if (((sj7) mk7Var.L0.get(i3)).a == i2) {
                        mk7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                mk7Var.M0 = null;
                mk7Var.N0.clear();
                mk7Var.getNotificationCenter().k(ex7.P2, new Object[0]);
                if (z) {
                    mk7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                xm9 xm9Var = (xm9) obj;
                if (i2 == xm9Var.D) {
                    xm9Var.A = false;
                    xm9Var.r(z);
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((oha) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 5:
                nsa nsaVar = (nsa) ((v87) obj).b;
                e eVar = nsaVar.k1;
                if (eVar != null) {
                    if (z) {
                        jud judVar = new jud();
                        judVar.tab = nsa.a0(i2, true);
                        judVar.channel = eVar.getMessagesController().j1(nsaVar.W0.id);
                        dxb dxbVar = nsaVar.W0;
                        dxbVar.flags2 |= TLObject.FLAG_22;
                        dxbVar.main_tab = judVar.tab;
                        kpdVar = judVar;
                    } else {
                        kpd kpdVar2 = new kpd();
                        pnc a0 = nsa.a0(i2, true);
                        kpdVar2.tab = a0;
                        l2d l2dVar = nsaVar.X0;
                        kpdVar = kpdVar2;
                        if (l2dVar != null) {
                            l2dVar.flags2 |= TLObject.FLAG_20;
                            l2dVar.main_tab = a0;
                            eVar.getMessagesStorage().r2(nsaVar.X0, true);
                            kpdVar = kpdVar2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(kpdVar, null);
                    nsaVar.T1(true);
                    break;
                }
                break;
            default:
                h7b h7bVar = (h7b) obj;
                if (z) {
                    h7bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) h7bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ga4(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
