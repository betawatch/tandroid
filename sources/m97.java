// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ ik6 c;
    public final /* synthetic */ ik6 d;

    public /* synthetic */ m97(ef7 ef7Var, ik6 ik6Var, ik6 ik6Var2, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = ik6Var;
        this.d = ik6Var2;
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
                ef7 ef7Var = this.b;
                ik6 ik6Var = this.c;
                ik6 ik6Var2 = this.d;
                if (ik6Var != null) {
                    int i = 0;
                    for (int m = ik6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) ik6Var.n(i);
                        ef7Var.Y(arrayList2, null, null, ik6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (ik6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    a77 a77Var = objArr == true ? SecretMediaViewer.d().g0 : null;
                    int m2 = ik6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = ik6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) ik6Var2.n(i2);
                        if (objArr == true && a77Var != null && a77Var.K1 == ef7Var.currentAccount && a77.B0(a77Var.k) == j && arrayList3.contains(Integer.valueOf(a77Var.e1()))) {
                            int e1 = a77Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            a77Var.I0 = true;
                            long T = ef7Var.T(e1, j);
                            arrayList = arrayList3;
                            ef7 ef7Var2 = ef7Var;
                            z = z2;
                            ef7Var = ef7Var2;
                            SecretMediaViewer.d().o1 = new l30((rf0) ef7Var2, T, j, e1, (byte) 4);
                            lq7 notificationCenter = ef7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = a77Var.k;
                            notificationCenter.k(49, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            uh7 messagesStorage = ef7Var.getMessagesStorage();
                            messagesStorage.a.c(new dh7(messagesStorage, arrayList, j, (byte) 2));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.c(new m97(ef7Var, ik6Var, ik6Var2, (byte) 3));
                break;
            case 1:
                ef7 ef7Var3 = this.b;
                ik6 ik6Var3 = this.c;
                ik6 ik6Var4 = this.d;
                ef7Var3.X = ik6Var3;
                ef7Var3.Y = ik6Var4;
                break;
            case 2:
                ef7 ef7Var4 = this.b;
                ik6 ik6Var5 = this.c;
                ik6 ik6Var6 = this.d;
                ef7Var4.M1 = true;
                uh7 messagesStorage2 = ef7Var4.getMessagesStorage();
                messagesStorage2.a.c(new qf7(messagesStorage2, ik6Var5, ik6Var6, b));
                break;
            default:
                ef7 ef7Var5 = this.b;
                Utilities.d.c(new m97(ef7Var5, this.c, this.d, (byte) 2));
                ef7Var5.N1 = 0;
                ef7Var5.O1 = null;
                ef7Var5.P1 = null;
                break;
        }
    }
}
