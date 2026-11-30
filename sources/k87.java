// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class k87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ ej6 c;
    public final /* synthetic */ ej6 d;

    public /* synthetic */ k87(ce7 ce7Var, ej6 ej6Var, ej6 ej6Var2, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = ej6Var;
        this.d = ej6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2 = false;
        byte b = 1;
        switch (this.a) {
            case 0:
                ce7 ce7Var = this.b;
                ej6 ej6Var = this.c;
                ej6 ej6Var2 = this.d;
                if (ej6Var != null) {
                    int i = 0;
                    for (int m = ej6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) ej6Var.n(i);
                        ce7Var.Y(arrayList2, null, null, ej6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (ej6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    y57 y57Var = objArr == true ? SecretMediaViewer.d().g0 : null;
                    int m2 = ej6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = ej6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) ej6Var2.n(i2);
                        if (objArr == true && y57Var != null && y57Var.K1 == ce7Var.currentAccount && y57.B0(y57Var.k) == j && arrayList3.contains(Integer.valueOf(y57Var.e1()))) {
                            int e1 = y57Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            y57Var.I0 = true;
                            long T = ce7Var.T(e1, j);
                            arrayList = arrayList3;
                            ce7 ce7Var2 = ce7Var;
                            z = z2;
                            ce7Var = ce7Var2;
                            SecretMediaViewer.d().o1 = new l30((rf0) ce7Var2, T, j, e1, (byte) 4);
                            ep7 notificationCenter = ce7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = y57Var.k;
                            notificationCenter.k(49, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            rg7 messagesStorage = ce7Var.getMessagesStorage();
                            messagesStorage.a.c(new ag7(messagesStorage, arrayList, j, (byte) 2));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.c(new k87(ce7Var, ej6Var, ej6Var2, (byte) 3));
                break;
            case 1:
                ce7 ce7Var3 = this.b;
                ej6 ej6Var3 = this.c;
                ej6 ej6Var4 = this.d;
                ce7Var3.X = ej6Var3;
                ce7Var3.Y = ej6Var4;
                break;
            case 2:
                ce7 ce7Var4 = this.b;
                ej6 ej6Var5 = this.c;
                ej6 ej6Var6 = this.d;
                ce7Var4.M1 = true;
                rg7 messagesStorage2 = ce7Var4.getMessagesStorage();
                messagesStorage2.a.c(new oe7(messagesStorage2, ej6Var5, ej6Var6, b));
                break;
            default:
                ce7 ce7Var5 = this.b;
                Utilities.d.c(new k87(ce7Var5, this.c, this.d, (byte) 2));
                ce7Var5.N1 = 0;
                ce7Var5.O1 = null;
                ce7Var5.P1 = null;
                break;
        }
    }
}
