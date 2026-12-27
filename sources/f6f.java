// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class f6f extends Thread {
    public final z5f a;

    public f6f(String str, z5f z5fVar, int i) {
        super(str);
        this.a = z5fVar;
    }

    public abstract void a();

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        mq4 mq4Var = this.a.d;
        int i = 0;
        if (mq4Var != null) {
            ArrayList arrayList = (ArrayList) mq4Var.q();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                qf5 qf5Var = (qf5) obj;
                try {
                    try {
                        qf5Var.getClass();
                    } catch (Throwable unused) {
                        qf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (mq4Var != null) {
            ArrayList arrayList2 = (ArrayList) mq4Var.q();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                qf5 qf5Var2 = (qf5) obj2;
                try {
                    try {
                        qf5Var2.getClass();
                    } catch (Throwable unused3) {
                        qf5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
