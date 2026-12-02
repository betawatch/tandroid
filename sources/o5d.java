// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class o5d extends Thread {
    public final i5d a;

    public o5d(String str, i5d i5dVar, int i) {
        super(str);
        this.a = i5dVar;
    }

    public abstract void a();

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        qk4 qk4Var = this.a.d;
        int i = 0;
        if (qk4Var != null) {
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                l75 l75Var = (l75) obj;
                try {
                    try {
                        l75Var.getClass();
                    } catch (Throwable unused) {
                        l75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (qk4Var != null) {
            ArrayList arrayList2 = (ArrayList) qk4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                l75 l75Var2 = (l75) obj2;
                try {
                    try {
                        l75Var2.getClass();
                    } catch (Throwable unused3) {
                        l75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
