// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class gj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ sp6 c;
    public final /* synthetic */ sp6 d;

    public /* synthetic */ gj7(mk7 mk7Var, sp6 sp6Var, sp6 sp6Var2, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = sp6Var;
        this.d = sp6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                mk7 mk7Var = this.b;
                sp6 sp6Var = this.c;
                sp6 sp6Var2 = this.d;
                if (sp6Var != null) {
                    int i = 0;
                    for (int m = sp6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) sp6Var.n(i);
                        mk7Var.Y(arrayList2, null, null, sp6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (sp6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    dc7 dc7Var = objArr == true ? SecretMediaViewer.d().j0 : null;
                    int m2 = sp6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = sp6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) sp6Var2.n(i2);
                        if (objArr == true && dc7Var != null && dc7Var.K1 == mk7Var.currentAccount && dc7.E0(dc7Var.k) == j && arrayList3.contains(Integer.valueOf(dc7Var.j1()))) {
                            int j1 = dc7Var.j1();
                            arrayList3.remove(Integer.valueOf(j1));
                            dc7Var.I0 = true;
                            long T = mk7Var.T(j1, j);
                            arrayList = arrayList3;
                            mk7 mk7Var2 = mk7Var;
                            z = z2;
                            mk7Var = mk7Var2;
                            SecretMediaViewer.d().r1 = new n50((ph0) mk7Var2, T, j, j1, (byte) 4);
                            ex7 notificationCenter = mk7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = dc7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            cn7 messagesStorage = mk7Var.getMessagesStorage();
                            messagesStorage.a.b(new im7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new gj7(mk7Var, sp6Var, sp6Var2, (byte) 3));
                break;
            case 1:
                mk7 mk7Var3 = this.b;
                sp6 sp6Var3 = this.c;
                sp6 sp6Var4 = this.d;
                mk7Var3.c0 = sp6Var3;
                mk7Var3.d0 = sp6Var4;
                break;
            case 2:
                mk7 mk7Var4 = this.b;
                sp6 sp6Var5 = this.c;
                sp6 sp6Var6 = this.d;
                mk7Var4.R1 = true;
                cn7 messagesStorage2 = mk7Var4.getMessagesStorage();
                messagesStorage2.a.b(new kh7(messagesStorage2, sp6Var5, sp6Var6, (byte) 7));
                break;
            default:
                mk7 mk7Var5 = this.b;
                Utilities.d.b(new gj7(mk7Var5, this.c, this.d, (byte) 2));
                mk7Var5.S1 = 0;
                mk7Var5.T1 = null;
                mk7Var5.U1 = null;
                break;
        }
    }
}
