// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class g97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ zj6 c;
    public final /* synthetic */ zj6 d;

    public /* synthetic */ g97(ye7 ye7Var, zj6 zj6Var, zj6 zj6Var2, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = zj6Var;
        this.d = zj6Var2;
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
                ye7 ye7Var = this.b;
                zj6 zj6Var = this.c;
                zj6 zj6Var2 = this.d;
                if (zj6Var != null) {
                    int i = 0;
                    for (int m = zj6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) zj6Var.n(i);
                        ye7Var.Y(arrayList2, null, null, zj6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (zj6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    s67 s67Var = objArr == true ? SecretMediaViewer.d().g0 : null;
                    int m2 = zj6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = zj6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) zj6Var2.n(i2);
                        if (objArr == true && s67Var != null && s67Var.K1 == ye7Var.currentAccount && s67.B0(s67Var.k) == j && arrayList3.contains(Integer.valueOf(s67Var.e1()))) {
                            int e1 = s67Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            s67Var.I0 = true;
                            long T = ye7Var.T(e1, j);
                            arrayList = arrayList3;
                            ye7 ye7Var2 = ye7Var;
                            z = z2;
                            ye7Var = ye7Var2;
                            SecretMediaViewer.d().o1 = new l40((rg0) ye7Var2, T, j, e1, (byte) 4);
                            op7 notificationCenter = ye7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = s67Var.k;
                            notificationCenter.k(49, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            nh7 messagesStorage = ye7Var.getMessagesStorage();
                            messagesStorage.a.c(new wg7(messagesStorage, arrayList, j, (byte) 2));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.c(new g97(ye7Var, zj6Var, zj6Var2, (byte) 3));
                break;
            case 1:
                ye7 ye7Var3 = this.b;
                zj6 zj6Var3 = this.c;
                zj6 zj6Var4 = this.d;
                ye7Var3.X = zj6Var3;
                ye7Var3.Y = zj6Var4;
                break;
            case 2:
                ye7 ye7Var4 = this.b;
                zj6 zj6Var5 = this.c;
                zj6 zj6Var6 = this.d;
                ye7Var4.M1 = true;
                nh7 messagesStorage2 = ye7Var4.getMessagesStorage();
                messagesStorage2.a.c(new kf7(messagesStorage2, zj6Var5, zj6Var6, b));
                break;
            default:
                ye7 ye7Var5 = this.b;
                Utilities.d.c(new g97(ye7Var5, this.c, this.d, (byte) 2));
                ye7Var5.N1 = 0;
                ye7Var5.O1 = null;
                ye7Var5.P1 = null;
                break;
        }
    }
}
