// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class sie {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(kyc kycVar) {
        boolean z;
        if (kycVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(kycVar);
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

    public static void c(n31 n31Var) {
        if (n31Var == null || n31Var.d == null) {
            return;
        }
        b();
        n31 n31Var2 = (n31) d.get(n31Var.a);
        if (n31Var2 != null) {
            n31Var2.d = n31Var.d;
        } else {
            c.add(n31Var);
            d.put(n31Var.a, n31Var);
        }
        byte b2 = 11;
        cn.r(new wd(b2));
        cn.h3(new wd(b2), 1000L);
    }
}
