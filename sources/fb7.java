// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class fb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ zl6 c;
    public final /* synthetic */ zl6 d;

    public /* synthetic */ fb7(yg7 yg7Var, zl6 zl6Var, zl6 zl6Var2, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = zl6Var;
        this.d = zl6Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        ArrayList arrayList;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                yg7 yg7Var = this.b;
                zl6 zl6Var = this.c;
                zl6 zl6Var2 = this.d;
                if (zl6Var != null) {
                    int i = 0;
                    for (int m = zl6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) zl6Var.n(i);
                        yg7Var.Y(arrayList2, null, null, zl6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (zl6Var2 != null) {
                    boolean z = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    s87 s87Var = z ? SecretMediaViewer.d().g0 : null;
                    int m2 = zl6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = zl6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) zl6Var2.n(i2);
                        if (z && s87Var != null && s87Var.K1 == yg7Var.currentAccount && s87.B0(s87Var.k) == j && arrayList3.contains(Integer.valueOf(s87Var.e1()))) {
                            int e1 = s87Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            s87Var.I0 = true;
                            long T = yg7Var.T(e1, j);
                            arrayList = arrayList3;
                            yg7 yg7Var2 = yg7Var;
                            b = b2;
                            yg7Var = yg7Var2;
                            SecretMediaViewer.d().o1 = new i40((og0) yg7Var2, T, j, e1, (byte) 4);
                            ds7 notificationCenter = yg7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[b] = s87Var.k;
                            notificationCenter.k(49, objArr);
                        } else {
                            b = b2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            oj7 messagesStorage = yg7Var.getMessagesStorage();
                            messagesStorage.a.c(new wi7(messagesStorage, arrayList, j, (byte) 2));
                        }
                        i2++;
                        b2 = b;
                    }
                }
                Utilities.d.c(new fb7(yg7Var, zl6Var, zl6Var2, (byte) 3));
                break;
            case 1:
                yg7 yg7Var3 = this.b;
                zl6 zl6Var3 = this.c;
                zl6 zl6Var4 = this.d;
                yg7Var3.X = zl6Var3;
                yg7Var3.Y = zl6Var4;
                break;
            case 2:
                yg7 yg7Var4 = this.b;
                zl6 zl6Var5 = this.c;
                zl6 zl6Var6 = this.d;
                yg7Var4.M1 = true;
                oj7 messagesStorage2 = yg7Var4.getMessagesStorage();
                messagesStorage2.a.c(new th7(messagesStorage2, zl6Var5, zl6Var6, b2));
                break;
            default:
                yg7 yg7Var5 = this.b;
                Utilities.d.c(new fb7(yg7Var5, this.c, this.d, (byte) 2));
                yg7Var5.N1 = 0;
                yg7Var5.O1 = null;
                yg7Var5.P1 = null;
                break;
        }
    }
}
