// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class td7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ uo6 c;
    public final /* synthetic */ uo6 d;

    public /* synthetic */ td7(mj7 mj7Var, uo6 uo6Var, uo6 uo6Var2, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = uo6Var;
        this.d = uo6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        byte b = 2;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                mj7 mj7Var = this.b;
                uo6 uo6Var = this.c;
                uo6 uo6Var2 = this.d;
                if (uo6Var != null) {
                    int m = uo6Var.m();
                    for (int i = 0; i < m; i++) {
                        ArrayList arrayList2 = (ArrayList) uo6Var.n(i);
                        mj7Var.Y(arrayList2, null, null, uo6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                    }
                }
                if (uo6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    bb7 bb7Var = objArr == true ? SecretMediaViewer.d().g0 : null;
                    int m2 = uo6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = uo6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) uo6Var2.n(i2);
                        if (objArr == true && bb7Var != null && bb7Var.K1 == mj7Var.currentAccount && bb7.B0(bb7Var.k) == j && arrayList3.contains(Integer.valueOf(bb7Var.f1()))) {
                            int f1 = bb7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            bb7Var.I0 = true;
                            long T = mj7Var.T(f1, j);
                            arrayList = arrayList3;
                            mj7 mj7Var2 = mj7Var;
                            z = z2;
                            mj7Var = mj7Var2;
                            SecretMediaViewer.d().o1 = new u40((zg0) mj7Var2, T, j, f1, (byte) 4);
                            sv7 notificationCenter = mj7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = bb7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            am7 messagesStorage = mj7Var.getMessagesStorage();
                            messagesStorage.a.b(new il7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new td7(mj7Var, uo6Var, uo6Var2, (byte) 3));
                break;
            case 1:
                mj7 mj7Var3 = this.b;
                uo6 uo6Var3 = this.c;
                uo6 uo6Var4 = this.d;
                mj7Var3.Z = uo6Var3;
                mj7Var3.a0 = uo6Var4;
                break;
            case 2:
                mj7 mj7Var4 = this.b;
                uo6 uo6Var5 = this.c;
                uo6 uo6Var6 = this.d;
                mj7Var4.O1 = true;
                am7 messagesStorage2 = mj7Var4.getMessagesStorage();
                messagesStorage2.a.b(new gj7(messagesStorage2, uo6Var5, uo6Var6, (byte) 2));
                break;
            default:
                mj7 mj7Var5 = this.b;
                Utilities.d.b(new td7(mj7Var5, this.c, this.d, b));
                mj7Var5.P1 = 0;
                mj7Var5.Q1 = null;
                mj7Var5.R1 = null;
                break;
        }
    }
}
