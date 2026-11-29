// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class dxd {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(rfc rfcVar) {
        boolean z;
        if (rfcVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(rfcVar);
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
        Utilities.e.c(new kd((byte) 12));
    }

    public static void c(n11 n11Var) {
        if (n11Var == null || n11Var.d == null) {
            return;
        }
        b();
        n11 n11Var2 = (n11) d.get(n11Var.a);
        if (n11Var2 != null) {
            n11Var2.d = n11Var.d;
        } else {
            c.add(n11Var);
            d.put(n11Var.a, n11Var);
        }
        byte b2 = 11;
        hm.r(new kd(b2));
        hm.d3(new kd(b2), 1000L);
    }
}
