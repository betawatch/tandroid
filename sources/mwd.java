// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class mwd {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(gfc gfcVar) {
        boolean z;
        if (gfcVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(gfcVar);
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
        Utilities.e.c(new jc((byte) 12));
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
        gl.r(new jc(b2));
        gl.e3(new jc(b2), 1000L);
    }
}
