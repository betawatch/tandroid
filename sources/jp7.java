// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class jp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ mv6 c;
    public final /* synthetic */ mv6 d;

    public /* synthetic */ jp7(pq7 pq7Var, mv6 mv6Var, mv6 mv6Var2, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = mv6Var;
        this.d = mv6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                pq7 pq7Var = this.b;
                mv6 mv6Var = this.c;
                mv6 mv6Var2 = this.d;
                if (mv6Var != null) {
                    int i = 0;
                    for (int m = mv6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) mv6Var.n(i);
                        pq7Var.Y(arrayList2, null, null, mv6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (mv6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    fi7 fi7Var = objArr == true ? SecretMediaViewer.d().j0 : null;
                    int m2 = mv6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = mv6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) mv6Var2.n(i2);
                        if (objArr == true && fi7Var != null && fi7Var.K1 == pq7Var.currentAccount && fi7.E0(fi7Var.k) == j && arrayList3.contains(Integer.valueOf(fi7Var.i1()))) {
                            int i1 = fi7Var.i1();
                            arrayList3.remove(Integer.valueOf(i1));
                            fi7Var.I0 = true;
                            long T = pq7Var.T(i1, j);
                            arrayList = arrayList3;
                            pq7 pq7Var2 = pq7Var;
                            z = z2;
                            pq7Var = pq7Var2;
                            SecretMediaViewer.d().r1 = new e60((li0) pq7Var2, T, j, i1, (byte) 4);
                            j38 notificationCenter = pq7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = fi7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            et7 messagesStorage = pq7Var.getMessagesStorage();
                            messagesStorage.a.b(new ms7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new jp7(pq7Var, mv6Var, mv6Var2, (byte) 3));
                break;
            case 1:
                pq7 pq7Var3 = this.b;
                mv6 mv6Var3 = this.c;
                mv6 mv6Var4 = this.d;
                pq7Var3.c0 = mv6Var3;
                pq7Var3.d0 = mv6Var4;
                break;
            case 2:
                pq7 pq7Var4 = this.b;
                mv6 mv6Var5 = this.c;
                mv6 mv6Var6 = this.d;
                pq7Var4.R1 = true;
                et7 messagesStorage2 = pq7Var4.getMessagesStorage();
                messagesStorage2.a.b(new vn7(messagesStorage2, mv6Var5, mv6Var6, (byte) 6));
                break;
            default:
                pq7 pq7Var5 = this.b;
                Utilities.d.b(new jp7(pq7Var5, this.c, this.d, (byte) 2));
                pq7Var5.S1 = 0;
                pq7Var5.T1 = null;
                pq7Var5.U1 = null;
                break;
        }
    }
}
