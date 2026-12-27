// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ dv6 c;
    public final /* synthetic */ dv6 d;

    public /* synthetic */ qo7(wp7 wp7Var, dv6 dv6Var, dv6 dv6Var2, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = dv6Var;
        this.d = dv6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                wp7 wp7Var = this.b;
                dv6 dv6Var = this.c;
                dv6 dv6Var2 = this.d;
                if (dv6Var != null) {
                    int i = 0;
                    for (int m = dv6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) dv6Var.n(i);
                        wp7Var.Y(arrayList2, null, null, dv6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (dv6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    hh7 hh7Var = objArr == true ? SecretMediaViewer.d().j0 : null;
                    int m2 = dv6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = dv6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) dv6Var2.n(i2);
                        if (objArr == true && hh7Var != null && hh7Var.K1 == wp7Var.currentAccount && hh7.E0(hh7Var.k) == j && arrayList3.contains(Integer.valueOf(hh7Var.i1()))) {
                            int i1 = hh7Var.i1();
                            arrayList3.remove(Integer.valueOf(i1));
                            hh7Var.I0 = true;
                            long T = wp7Var.T(i1, j);
                            arrayList = arrayList3;
                            wp7 wp7Var2 = wp7Var;
                            z = z2;
                            wp7Var = wp7Var2;
                            SecretMediaViewer.d().r1 = new c60((ii0) wp7Var2, T, j, i1, (byte) 4);
                            q28 notificationCenter = wp7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = hh7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            ms7 messagesStorage = wp7Var.getMessagesStorage();
                            messagesStorage.a.b(new tr7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new qo7(wp7Var, dv6Var, dv6Var2, (byte) 3));
                break;
            case 1:
                wp7 wp7Var3 = this.b;
                dv6 dv6Var3 = this.c;
                dv6 dv6Var4 = this.d;
                wp7Var3.c0 = dv6Var3;
                wp7Var3.d0 = dv6Var4;
                break;
            case 2:
                wp7 wp7Var4 = this.b;
                dv6 dv6Var5 = this.c;
                dv6 dv6Var6 = this.d;
                wp7Var4.R1 = true;
                ms7 messagesStorage2 = wp7Var4.getMessagesStorage();
                messagesStorage2.a.b(new cn7(messagesStorage2, dv6Var5, dv6Var6, (byte) 6));
                break;
            default:
                wp7 wp7Var5 = this.b;
                Utilities.d.b(new qo7(wp7Var5, this.c, this.d, (byte) 2));
                wp7Var5.S1 = 0;
                wp7Var5.T1 = null;
                wp7Var5.U1 = null;
                break;
        }
    }
}
