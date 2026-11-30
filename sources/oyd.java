// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class oyd {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(ngc ngcVar) {
        boolean z;
        if (ngcVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(ngcVar);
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
        Utilities.e.c(new kc((byte) 12));
    }

    public static void c(o01 o01Var) {
        if (o01Var == null || o01Var.d == null) {
            return;
        }
        b();
        o01 o01Var2 = (o01) d.get(o01Var.a);
        if (o01Var2 != null) {
            o01Var2.d = o01Var.d;
        } else {
            c.add(o01Var);
            d.put(o01Var.a, o01Var);
        }
        byte b2 = 11;
        hl.r(new kc(b2));
        hl.e3(new kc(b2), 1000L);
    }
}
