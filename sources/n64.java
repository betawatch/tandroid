// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n64 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n64(Object obj, int i, boolean z, byte b) {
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
        ryd rydVar;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                w64 w64Var = (w64) obj;
                p93 p93Var = w64Var.Q;
                byte b2 = w64Var.a[i2].a.b;
                cl U = p93Var.U();
                p93Var.V(U, 1033, new l93(U, i2, b2, z));
                break;
            case 1:
                d41 b0 = d41.b0((fg4) obj);
                if (z) {
                    G = md6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = md6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                w31 I = b0.I(i, G, md6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                rd7 rd7Var = (rd7) obj;
                int i3 = 0;
                while (i3 < rd7Var.L0.size()) {
                    if (((xc7) rd7Var.L0.get(i3)).a == i2) {
                        rd7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                rd7Var.M0 = null;
                rd7Var.N0.clear();
                rd7Var.getNotificationCenter().k(jq7.P2, new Object[0]);
                if (z) {
                    rd7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                pd9 pd9Var = (pd9) obj;
                if (i2 == pd9Var.D) {
                    pd9Var.A = false;
                    pd9Var.r(z);
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((u6a) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 5:
                yga ygaVar = (yga) ((mq6) obj).b;
                e eVar = ygaVar.k1;
                if (eVar != null) {
                    if (z) {
                        q3e q3eVar = new q3e();
                        q3eVar.tab = yga.a0(i2, true);
                        q3eVar.channel = eVar.getMessagesController().j1(ygaVar.W0.id);
                        nlb nlbVar = ygaVar.W0;
                        nlbVar.flags2 |= TLObject.FLAG_22;
                        nlbVar.main_tab = q3eVar.tab;
                        rydVar = q3eVar;
                    } else {
                        ryd rydVar2 = new ryd();
                        upc a0 = yga.a0(i2, true);
                        rydVar2.tab = a0;
                        x8d x8dVar = ygaVar.X0;
                        rydVar = rydVar2;
                        if (x8dVar != null) {
                            x8dVar.flags2 |= TLObject.FLAG_20;
                            x8dVar.main_tab = a0;
                            eVar.getMessagesStorage().r2(ygaVar.X0, true);
                            rydVar = rydVar2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(rydVar, null);
                    ygaVar.T1(true);
                    break;
                }
                break;
            default:
                nva nvaVar = (nva) obj;
                if (z) {
                    nvaVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) nvaVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ n64(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
