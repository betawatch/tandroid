// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class na7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ fl6 c;
    public final /* synthetic */ fl6 d;

    public /* synthetic */ na7(fg7 fg7Var, fl6 fl6Var, fl6 fl6Var2, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = fl6Var;
        this.d = fl6Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        ArrayList arrayList;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                fg7 fg7Var = this.b;
                fl6 fl6Var = this.c;
                fl6 fl6Var2 = this.d;
                if (fl6Var != null) {
                    int i = 0;
                    for (int m = fl6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) fl6Var.n(i);
                        fg7Var.Y(arrayList2, null, null, fl6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (fl6Var2 != null) {
                    boolean z = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    z77 z77Var = z ? SecretMediaViewer.d().g0 : null;
                    int m2 = fl6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = fl6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) fl6Var2.n(i2);
                        if (z && z77Var != null && z77Var.K1 == fg7Var.currentAccount && z77.B0(z77Var.k) == j && arrayList3.contains(Integer.valueOf(z77Var.e1()))) {
                            int e1 = z77Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            z77Var.I0 = true;
                            long T = fg7Var.T(e1, j);
                            arrayList = arrayList3;
                            fg7 fg7Var2 = fg7Var;
                            b = b2;
                            fg7Var = fg7Var2;
                            SecretMediaViewer.d().o1 = new v30((bg0) fg7Var2, T, j, e1, (byte) 4);
                            or7 notificationCenter = fg7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[b] = z77Var.k;
                            notificationCenter.k(49, objArr);
                        } else {
                            b = b2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            vi7 messagesStorage = fg7Var.getMessagesStorage();
                            messagesStorage.a.c(new di7(messagesStorage, arrayList, j, (byte) 2));
                        }
                        i2++;
                        b2 = b;
                    }
                }
                Utilities.d.c(new na7(fg7Var, fl6Var, fl6Var2, (byte) 3));
                break;
            case 1:
                fg7 fg7Var3 = this.b;
                fl6 fl6Var3 = this.c;
                fl6 fl6Var4 = this.d;
                fg7Var3.X = fl6Var3;
                fg7Var3.Y = fl6Var4;
                break;
            case 2:
                fg7 fg7Var4 = this.b;
                fl6 fl6Var5 = this.c;
                fl6 fl6Var6 = this.d;
                fg7Var4.M1 = true;
                vi7 messagesStorage2 = fg7Var4.getMessagesStorage();
                messagesStorage2.a.c(new ah7(messagesStorage2, fl6Var5, fl6Var6, b2));
                break;
            default:
                fg7 fg7Var5 = this.b;
                Utilities.d.c(new na7(fg7Var5, this.c, this.d, (byte) 2));
                fg7Var5.N1 = 0;
                fg7Var5.O1 = null;
                fg7Var5.P1 = null;
                break;
        }
    }
}
