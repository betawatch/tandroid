// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fa4(Object obj, int i, boolean z, byte b) {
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
        pmd pmdVar;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                oa4 oa4Var = (oa4) obj;
                ic3 ic3Var = oa4Var.Q;
                byte b2 = oa4Var.a[i2].a.b;
                al U = ic3Var.U();
                ic3Var.V(U, 1033, new ec3(U, i2, b2, z));
                break;
            case 1:
                u41 b0 = u41.b0((hk4) obj);
                if (z) {
                    G = ki6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = ki6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                n41 I = b0.I(i, G, ki6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                gj7 gj7Var = (gj7) obj;
                int i3 = 0;
                while (i3 < gj7Var.L0.size()) {
                    if (((ni7) gj7Var.L0.get(i3)).a == i2) {
                        gj7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                gj7Var.M0 = null;
                gj7Var.N0.clear();
                gj7Var.getNotificationCenter().k(yv7.P2, new Object[0]);
                if (z) {
                    gj7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                dl9 dl9Var = (dl9) obj;
                if (i2 == dl9Var.C) {
                    dl9Var.z = false;
                    dl9Var.q(z);
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((vfa) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 5:
                uqa uqaVar = (uqa) ((p77) obj).b;
                e eVar = uqaVar.k1;
                if (eVar != null) {
                    if (z) {
                        ord ordVar = new ord();
                        ordVar.tab = uqa.a0(i2, true);
                        ordVar.channel = eVar.getMessagesController().j1(uqaVar.W0.id);
                        vub vubVar = uqaVar.W0;
                        vubVar.flags2 |= TLObject.FLAG_22;
                        vubVar.main_tab = ordVar.tab;
                        pmdVar = ordVar;
                    } else {
                        pmd pmdVar2 = new pmd();
                        xkc a0 = uqa.a0(i2, true);
                        pmdVar2.tab = a0;
                        rzc rzcVar = uqaVar.X0;
                        pmdVar = pmdVar2;
                        if (rzcVar != null) {
                            rzcVar.flags2 |= TLObject.FLAG_20;
                            rzcVar.main_tab = a0;
                            eVar.getMessagesStorage().q2(uqaVar.X0, true);
                            pmdVar = pmdVar2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(pmdVar, null);
                    uqaVar.T1(true);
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

    public /* synthetic */ fa4(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
