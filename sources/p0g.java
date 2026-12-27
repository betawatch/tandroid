// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class p0g {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(ege egeVar) {
        boolean z;
        if (egeVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(egeVar);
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

    public static void c(g31 g31Var) {
        if (g31Var == null || g31Var.d == null) {
            return;
        }
        b();
        g31 g31Var2 = (g31) d.get(g31Var.a);
        if (g31Var2 != null) {
            g31Var2.d = g31Var.d;
        } else {
            c.add(g31Var);
            d.put(g31Var.a, g31Var);
        }
        byte b2 = 11;
        an.r(new wd(b2));
        an.i3(new wd(b2), 1000L);
    }
}
