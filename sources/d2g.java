// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class d2g {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(qhe qheVar) {
        boolean z;
        if (qheVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(qheVar);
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
        Utilities.e.b(new wd((byte) 12));
    }

    public static void c(h31 h31Var) {
        if (h31Var == null || h31Var.d == null) {
            return;
        }
        b();
        h31 h31Var2 = (h31) d.get(h31Var.a);
        if (h31Var2 != null) {
            h31Var2.d = h31Var.d;
        } else {
            c.add(h31Var);
            d.put(h31Var.a, h31Var);
        }
        byte b2 = 11;
        an.r(new wd(b2));
        an.i3(new wd(b2), 1000L);
    }
}
