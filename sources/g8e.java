// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class g8e {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(cqc cqcVar) {
        boolean z;
        if (cqcVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(cqcVar);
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

    public static void c(t11 t11Var) {
        if (t11Var == null || t11Var.d == null) {
            return;
        }
        b();
        t11 t11Var2 = (t11) d.get(t11Var.a);
        if (t11Var2 != null) {
            t11Var2.d = t11Var.d;
        } else {
            c.add(t11Var);
            d.put(t11Var.a, t11Var);
        }
        byte b2 = 11;
        bm.r(new vc(b2));
        bm.h3(new vc(b2), 1000L);
    }
}
