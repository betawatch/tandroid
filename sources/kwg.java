// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class kwg {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(ubf ubfVar) {
        boolean z;
        if (ubfVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(ubfVar);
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
        Utilities.e.b(new sd((byte) 12));
    }

    public static void c(g21 g21Var) {
        if (g21Var == null || g21Var.d == null) {
            return;
        }
        b();
        g21 g21Var2 = (g21) d.get(g21Var.a);
        if (g21Var2 != null) {
            g21Var2.d = g21Var.d;
        } else {
            c.add(g21Var);
            d.put(g21Var.a, g21Var);
        }
        byte b2 = 11;
        nm.r(new sd(b2));
        nm.i3(new sd(b2), 1000L);
    }
}
