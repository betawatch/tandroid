// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ep7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ fv6 c;
    public final /* synthetic */ fv6 d;

    public /* synthetic */ ep7(kq7 kq7Var, fv6 fv6Var, fv6 fv6Var2, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = fv6Var;
        this.d = fv6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                kq7 kq7Var = this.b;
                fv6 fv6Var = this.c;
                fv6 fv6Var2 = this.d;
                if (fv6Var != null) {
                    int i = 0;
                    for (int m = fv6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) fv6Var.n(i);
                        kq7Var.Y(arrayList2, null, null, fv6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (fv6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    vh7 vh7Var = objArr == true ? SecretMediaViewer.d().j0 : null;
                    int m2 = fv6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = fv6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) fv6Var2.n(i2);
                        if (objArr == true && vh7Var != null && vh7Var.K1 == kq7Var.currentAccount && vh7.E0(vh7Var.k) == j && arrayList3.contains(Integer.valueOf(vh7Var.i1()))) {
                            int i1 = vh7Var.i1();
                            arrayList3.remove(Integer.valueOf(i1));
                            vh7Var.I0 = true;
                            long T = kq7Var.T(i1, j);
                            arrayList = arrayList3;
                            kq7 kq7Var2 = kq7Var;
                            z = z2;
                            kq7Var = kq7Var2;
                            SecretMediaViewer.d().r1 = new c60((ii0) kq7Var2, T, j, i1, (byte) 4);
                            e38 notificationCenter = kq7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = vh7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            at7 messagesStorage = kq7Var.getMessagesStorage();
                            messagesStorage.a.b(new hs7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new ep7(kq7Var, fv6Var, fv6Var2, (byte) 3));
                break;
            case 1:
                kq7 kq7Var3 = this.b;
                fv6 fv6Var3 = this.c;
                fv6 fv6Var4 = this.d;
                kq7Var3.c0 = fv6Var3;
                kq7Var3.d0 = fv6Var4;
                break;
            case 2:
                kq7 kq7Var4 = this.b;
                fv6 fv6Var5 = this.c;
                fv6 fv6Var6 = this.d;
                kq7Var4.R1 = true;
                at7 messagesStorage2 = kq7Var4.getMessagesStorage();
                messagesStorage2.a.b(new rn7(messagesStorage2, fv6Var5, fv6Var6, (byte) 6));
                break;
            default:
                kq7 kq7Var5 = this.b;
                Utilities.d.b(new ep7(kq7Var5, this.c, this.d, (byte) 2));
                kq7Var5.S1 = 0;
                kq7Var5.T1 = null;
                kq7Var5.U1 = null;
                break;
        }
    }
}
