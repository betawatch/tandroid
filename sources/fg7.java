// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ lm6 c;
    public final /* synthetic */ lm6 d;

    public /* synthetic */ fg7(kh7 kh7Var, lm6 lm6Var, lm6 lm6Var2, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = lm6Var;
        this.d = lm6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                kh7 kh7Var = this.b;
                lm6 lm6Var = this.c;
                lm6 lm6Var2 = this.d;
                if (lm6Var != null) {
                    int i = 0;
                    for (int m = lm6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) lm6Var.n(i);
                        kh7Var.Y(arrayList2, null, null, lm6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (lm6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    e97 e97Var = objArr == true ? SecretMediaViewer.d().g0 : null;
                    int m2 = lm6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = lm6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) lm6Var2.n(i2);
                        if (objArr == true && e97Var != null && e97Var.K1 == kh7Var.currentAccount && e97.B0(e97Var.k) == j && arrayList3.contains(Integer.valueOf(e97Var.f1()))) {
                            int f1 = e97Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            e97Var.I0 = true;
                            long T = kh7Var.T(f1, j);
                            arrayList = arrayList3;
                            kh7 kh7Var2 = kh7Var;
                            z = z2;
                            kh7Var = kh7Var2;
                            SecretMediaViewer.d().o1 = new j40((pg0) kh7Var2, T, j, f1, (byte) 4);
                            rt7 notificationCenter = kh7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = e97Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            ak7 messagesStorage = kh7Var.getMessagesStorage();
                            messagesStorage.a.b(new hj7(messagesStorage, arrayList, j, (byte) 2));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new fg7(kh7Var, lm6Var, lm6Var2, (byte) 3));
                break;
            case 1:
                kh7 kh7Var3 = this.b;
                lm6 lm6Var3 = this.c;
                lm6 lm6Var4 = this.d;
                kh7Var3.Z = lm6Var3;
                kh7Var3.a0 = lm6Var4;
                break;
            case 2:
                kh7 kh7Var4 = this.b;
                lm6 lm6Var5 = this.c;
                lm6 lm6Var6 = this.d;
                kh7Var4.O1 = true;
                ak7 messagesStorage2 = kh7Var4.getMessagesStorage();
                messagesStorage2.a.b(new wh7(messagesStorage2, lm6Var5, lm6Var6, (byte) 1));
                break;
            default:
                kh7 kh7Var5 = this.b;
                Utilities.d.b(new fg7(kh7Var5, this.c, this.d, (byte) 2));
                kh7Var5.P1 = 0;
                kh7Var5.Q1 = null;
                kh7Var5.R1 = null;
                break;
        }
    }
}
