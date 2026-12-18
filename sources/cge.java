// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class cge {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(yvc yvcVar) {
        boolean z;
        if (yvcVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(yvcVar);
            z = true;
        }
        b();
        if (z) {
            return null;
        }
        return c;
    }

    public static void b() {
        if (a || b) {
            return;
        }
        a = true;
        c = new ArrayList();
        d = new LongSparseArray();
        Utilities.e.b(new vc((byte) 12));
    }

    public static void c(n21 n21Var) {
        if (n21Var == null || n21Var.d == null) {
            return;
        }
        b();
        n21 n21Var2 = (n21) d.get(n21Var.a);
        if (n21Var2 != null) {
            n21Var2.d = n21Var.d;
        } else {
            c.add(n21Var);
            d.put(n21Var.a, n21Var);
        }
        byte b2 = 11;
        cm.r(new vc(b2));
        cm.g3(new vc(b2), 1000L);
    }
}
