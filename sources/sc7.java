// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class sc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ vn6 c;
    public final /* synthetic */ vn6 d;

    public /* synthetic */ sc7(li7 li7Var, vn6 vn6Var, vn6 vn6Var2, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = vn6Var;
        this.d = vn6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        byte b = 2;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                li7 li7Var = this.b;
                vn6 vn6Var = this.c;
                vn6 vn6Var2 = this.d;
                if (vn6Var != null) {
                    int m = vn6Var.m();
                    for (int i = 0; i < m; i++) {
                        ArrayList arrayList2 = (ArrayList) vn6Var.n(i);
                        li7Var.Y(arrayList2, null, null, vn6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                    }
                }
                if (vn6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    ca7 ca7Var = objArr == true ? SecretMediaViewer.d().g0 : null;
                    int m2 = vn6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = vn6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) vn6Var2.n(i2);
                        if (objArr == true && ca7Var != null && ca7Var.K1 == li7Var.currentAccount && ca7.B0(ca7Var.k) == j && arrayList3.contains(Integer.valueOf(ca7Var.f1()))) {
                            int f1 = ca7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            ca7Var.I0 = true;
                            long T = li7Var.T(f1, j);
                            arrayList = arrayList3;
                            li7 li7Var2 = li7Var;
                            z = z2;
                            li7Var = li7Var2;
                            SecretMediaViewer.d().o1 = new t40((zg0) li7Var2, T, j, f1, (byte) 4);
                            ru7 notificationCenter = li7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = ca7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            zk7 messagesStorage = li7Var.getMessagesStorage();
                            messagesStorage.a.b(new hk7(messagesStorage, arrayList, j, (byte) 2));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new sc7(li7Var, vn6Var, vn6Var2, (byte) 3));
                break;
            case 1:
                li7 li7Var3 = this.b;
                vn6 vn6Var3 = this.c;
                vn6 vn6Var4 = this.d;
                li7Var3.Z = vn6Var3;
                li7Var3.a0 = vn6Var4;
                break;
            case 2:
                li7 li7Var4 = this.b;
                vn6 vn6Var5 = this.c;
                vn6 vn6Var6 = this.d;
                li7Var4.O1 = true;
                zk7 messagesStorage2 = li7Var4.getMessagesStorage();
                messagesStorage2.a.b(new fi7(messagesStorage2, vn6Var5, vn6Var6, (byte) 2));
                break;
            default:
                li7 li7Var5 = this.b;
                Utilities.d.b(new sc7(li7Var5, this.c, this.d, b));
                li7Var5.P1 = 0;
                li7Var5.Q1 = null;
                li7Var5.R1 = null;
                break;
        }
    }
}
