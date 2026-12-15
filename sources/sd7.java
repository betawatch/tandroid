// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class sd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ to6 c;
    public final /* synthetic */ to6 d;

    public /* synthetic */ sd7(lj7 lj7Var, to6 to6Var, to6 to6Var2, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = to6Var;
        this.d = to6Var2;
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
                lj7 lj7Var = this.b;
                to6 to6Var = this.c;
                to6 to6Var2 = this.d;
                if (to6Var != null) {
                    int m = to6Var.m();
                    for (int i = 0; i < m; i++) {
                        ArrayList arrayList2 = (ArrayList) to6Var.n(i);
                        lj7Var.Y(arrayList2, null, null, to6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                    }
                }
                if (to6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    ab7 ab7Var = objArr == true ? SecretMediaViewer.d().g0 : null;
                    int m2 = to6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = to6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) to6Var2.n(i2);
                        if (objArr == true && ab7Var != null && ab7Var.K1 == lj7Var.currentAccount && ab7.B0(ab7Var.k) == j && arrayList3.contains(Integer.valueOf(ab7Var.f1()))) {
                            int f1 = ab7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            ab7Var.I0 = true;
                            long T = lj7Var.T(f1, j);
                            arrayList = arrayList3;
                            lj7 lj7Var2 = lj7Var;
                            z = z2;
                            lj7Var = lj7Var2;
                            SecretMediaViewer.d().o1 = new u40((zg0) lj7Var2, T, j, f1, (byte) 4);
                            rv7 notificationCenter = lj7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = ab7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            zl7 messagesStorage = lj7Var.getMessagesStorage();
                            messagesStorage.a.b(new hl7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new sd7(lj7Var, to6Var, to6Var2, (byte) 3));
                break;
            case 1:
                lj7 lj7Var3 = this.b;
                to6 to6Var3 = this.c;
                to6 to6Var4 = this.d;
                lj7Var3.Z = to6Var3;
                lj7Var3.a0 = to6Var4;
                break;
            case 2:
                lj7 lj7Var4 = this.b;
                to6 to6Var5 = this.c;
                to6 to6Var6 = this.d;
                lj7Var4.O1 = true;
                zl7 messagesStorage2 = lj7Var4.getMessagesStorage();
                messagesStorage2.a.b(new fj7(messagesStorage2, to6Var5, to6Var6, (byte) 2));
                break;
            default:
                lj7 lj7Var5 = this.b;
                Utilities.d.b(new sd7(lj7Var5, this.c, this.d, b));
                lj7Var5.P1 = 0;
                lj7Var5.Q1 = null;
                lj7Var5.R1 = null;
                break;
        }
    }
}
