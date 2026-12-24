// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class jj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ kp6 c;
    public final /* synthetic */ kp6 d;

    public /* synthetic */ jj7(pk7 pk7Var, kp6 kp6Var, kp6 kp6Var2, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = kp6Var;
        this.d = kp6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                pk7 pk7Var = this.b;
                kp6 kp6Var = this.c;
                kp6 kp6Var2 = this.d;
                if (kp6Var != null) {
                    int i = 0;
                    for (int m = kp6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) kp6Var.n(i);
                        pk7Var.Y(arrayList2, null, null, kp6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (kp6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    fc7 fc7Var = objArr == true ? SecretMediaViewer.d().g0 : null;
                    int m2 = kp6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = kp6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) kp6Var2.n(i2);
                        if (objArr == true && fc7Var != null && fc7Var.K1 == pk7Var.currentAccount && fc7.E0(fc7Var.k) == j && arrayList3.contains(Integer.valueOf(fc7Var.i1()))) {
                            int i1 = fc7Var.i1();
                            arrayList3.remove(Integer.valueOf(i1));
                            fc7Var.I0 = true;
                            long T = pk7Var.T(i1, j);
                            arrayList = arrayList3;
                            pk7 pk7Var2 = pk7Var;
                            z = z2;
                            pk7Var = pk7Var2;
                            SecretMediaViewer.d().o1 = new u40((zg0) pk7Var2, T, j, i1, (byte) 4);
                            xw7 notificationCenter = pk7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = fc7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            en7 messagesStorage = pk7Var.getMessagesStorage();
                            messagesStorage.a.b(new mm7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new jj7(pk7Var, kp6Var, kp6Var2, (byte) 3));
                break;
            case 1:
                pk7 pk7Var3 = this.b;
                kp6 kp6Var3 = this.c;
                kp6 kp6Var4 = this.d;
                pk7Var3.Z = kp6Var3;
                pk7Var3.a0 = kp6Var4;
                break;
            case 2:
                pk7 pk7Var4 = this.b;
                kp6 kp6Var5 = this.c;
                kp6 kp6Var6 = this.d;
                pk7Var4.O1 = true;
                en7 messagesStorage2 = pk7Var4.getMessagesStorage();
                messagesStorage2.a.b(new ki7(messagesStorage2, kp6Var5, kp6Var6, (byte) 5));
                break;
            default:
                pk7 pk7Var5 = this.b;
                Utilities.d.b(new jj7(pk7Var5, this.c, this.d, (byte) 2));
                pk7Var5.P1 = 0;
                pk7Var5.Q1 = null;
                pk7Var5.R1 = null;
                break;
        }
    }
}
