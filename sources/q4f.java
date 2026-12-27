// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class q4f extends Thread {
    public final k4f a;

    public q4f(String str, k4f k4fVar, int i) {
        super(str);
        this.a = k4fVar;
    }

    public abstract void a();

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        lq4 lq4Var = this.a.d;
        int i = 0;
        if (lq4Var != null) {
            ArrayList arrayList = (ArrayList) lq4Var.q();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                of5 of5Var = (of5) obj;
                try {
                    try {
                        of5Var.getClass();
                    } catch (Throwable unused) {
                        of5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (lq4Var != null) {
            ArrayList arrayList2 = (ArrayList) lq4Var.q();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                of5 of5Var2 = (of5) obj2;
                try {
                    try {
                        of5Var2.getClass();
                    } catch (Throwable unused3) {
                        of5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
