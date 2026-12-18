// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ cu6 c;
    public final /* synthetic */ cu6 d;

    public /* synthetic */ lj7(ep7 ep7Var, cu6 cu6Var, cu6 cu6Var2, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = cu6Var;
        this.d = cu6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i;
        ArrayList arrayList;
        byte b = 3;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ep7 ep7Var = this.b;
                cu6 cu6Var = this.c;
                cu6 cu6Var2 = this.d;
                if (cu6Var != null) {
                    int i2 = 0;
                    for (int m = cu6Var.m(); i2 < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) cu6Var.n(i2);
                        ep7Var.Y(arrayList2, null, null, cu6Var.j(i2), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i2++;
                    }
                }
                if (cu6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    ug7 ug7Var = objArr == true ? SecretMediaViewer.d().j0 : null;
                    int m2 = cu6Var2.m();
                    int i3 = 0;
                    while (i3 < m2) {
                        long j = cu6Var2.j(i3);
                        ArrayList arrayList3 = (ArrayList) cu6Var2.n(i3);
                        if (objArr == true && ug7Var != null && ug7Var.K1 == ep7Var.currentAccount && ug7.B0(ug7Var.k) == j && arrayList3.contains(Integer.valueOf(ug7Var.f1()))) {
                            int f1 = ug7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            ug7Var.I0 = true;
                            long T = ep7Var.T(f1, j);
                            z = z2;
                            i = i3;
                            ep7 ep7Var2 = ep7Var;
                            arrayList = arrayList3;
                            ep7Var = ep7Var2;
                            SecretMediaViewer.d().r1 = new e50((kh0) ep7Var2, T, j, f1, (byte) 4);
                            v18 notificationCenter = ep7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = ug7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            i = i3;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            sr7 messagesStorage = ep7Var.getMessagesStorage();
                            messagesStorage.a.b(new ar7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i3 = i + 1;
                        z2 = z;
                    }
                }
                Utilities.d.b(new lj7(ep7Var, cu6Var, cu6Var2, b));
                break;
            case 1:
                ep7 ep7Var3 = this.b;
                cu6 cu6Var3 = this.c;
                cu6 cu6Var4 = this.d;
                ep7Var3.c0 = cu6Var3;
                ep7Var3.d0 = cu6Var4;
                break;
            case 2:
                ep7 ep7Var4 = this.b;
                cu6 cu6Var5 = this.c;
                cu6 cu6Var6 = this.d;
                ep7Var4.R1 = true;
                sr7 messagesStorage2 = ep7Var4.getMessagesStorage();
                messagesStorage2.a.b(new ln7(messagesStorage2, cu6Var5, cu6Var6, (byte) 3));
                break;
            default:
                ep7 ep7Var5 = this.b;
                Utilities.d.b(new lj7(ep7Var5, this.c, this.d, (byte) 2));
                ep7Var5.S1 = 0;
                ep7Var5.T1 = null;
                ep7Var5.U1 = null;
                break;
        }
    }
}
