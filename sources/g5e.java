// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class g5e {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(xmc xmcVar) {
        boolean z;
        if (xmcVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(xmcVar);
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

    public static void c(w11 w11Var) {
        if (w11Var == null || w11Var.d == null) {
            return;
        }
        b();
        w11 w11Var2 = (w11) d.get(w11Var.a);
        if (w11Var2 != null) {
            w11Var2.d = w11Var.d;
        } else {
            c.add(w11Var);
            d.put(w11Var.a, w11Var);
        }
        byte b2 = 11;
        bm.r(new vc(b2));
        bm.g3(new vc(b2), 1000L);
    }
}
