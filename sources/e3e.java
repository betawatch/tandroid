// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class e3e {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(xkc xkcVar) {
        boolean z;
        if (xkcVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(xkcVar);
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
        Utilities.e.b(new uc((byte) 12));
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
        am.r(new uc(b2));
        am.g3(new uc(b2), 1000L);
    }
}
