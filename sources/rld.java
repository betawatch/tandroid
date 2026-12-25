// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class rld extends Thread {
    public final lld a;

    public rld(String str, lld lldVar, int i) {
        super(str);
        this.a = lldVar;
    }

    public abstract void a();

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        tq4 tq4Var = this.a.d;
        int i = 0;
        if (tq4Var != null) {
            ArrayList arrayList = (ArrayList) tq4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        uf5Var.getClass();
                    } catch (Throwable unused) {
                        uf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (tq4Var != null) {
            ArrayList arrayList2 = (ArrayList) tq4Var.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                uf5 uf5Var2 = (uf5) obj2;
                try {
                    try {
                        uf5Var2.getClass();
                    } catch (Throwable unused3) {
                        uf5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
