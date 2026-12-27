// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ td4(Object obj, int i, boolean z, byte b) {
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
        ctc ctcVar;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ce4 ce4Var = (ce4) obj;
                ef3 ef3Var = ce4Var.Q;
                byte b2 = ce4Var.a[i2].a.b;
                nl U = ef3Var.U();
                ef3Var.V(U, 1033, new af3(U, i2, b2, z));
                break;
            case 1:
                w51 b0 = w51.b0((yn4) obj);
                if (z) {
                    G = oo6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = oo6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                p51 I = b0.I(i, G, oo6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                wp7 wp7Var = (wp7) obj;
                int i3 = 0;
                while (i3 < wp7Var.L0.size()) {
                    if (((cp7) wp7Var.L0.get(i3)).a == i2) {
                        wp7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                wp7Var.M0 = null;
                wp7Var.N0.clear();
                wp7Var.getNotificationCenter().k(q28.P2, new Object[0]);
                if (z) {
                    wp7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                kt9 kt9Var = (kt9) obj;
                if (i2 == kt9Var.C) {
                    kt9Var.z = false;
                    kt9Var.q(z);
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((xoa) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 5:
                t0b t0bVar = ((rya) obj).a;
                e eVar = t0bVar.k1;
                if (eVar != null) {
                    if (z) {
                        dyc dycVar = new dyc();
                        dycVar.tab = t0b.Z(i2, true);
                        dycVar.channel = eVar.getMessagesController().j1(t0bVar.W0.id);
                        TLRPC.ChatFull chatFull = t0bVar.W0;
                        chatFull.flags2 |= TLObject.FLAG_22;
                        chatFull.main_tab = dycVar.tab;
                        ctcVar = dycVar;
                    } else {
                        ctc ctcVar2 = new ctc();
                        w5c Z = t0b.Z(i2, true);
                        ctcVar2.tab = Z;
                        TLRPC.UserFull userFull = t0bVar.X0;
                        ctcVar = ctcVar2;
                        if (userFull != null) {
                            userFull.flags2 |= TLObject.FLAG_20;
                            userFull.main_tab = Z;
                            eVar.getMessagesStorage().q2(t0bVar.X0, true);
                            ctcVar = ctcVar2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(ctcVar, null);
                    t0bVar.S1(true);
                    break;
                }
                break;
            default:
                tfb tfbVar = (tfb) obj;
                if (z) {
                    tfbVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) tfbVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ td4(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
