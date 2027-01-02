// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class j4h {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(xjf xjfVar) {
        boolean z;
        if (xjfVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(xjfVar);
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
        Utilities.e.b(new ud((byte) 12));
    }

    public static void c(p11 p11Var) {
        if (p11Var == null || p11Var.d == null) {
            return;
        }
        b();
        p11 p11Var2 = (p11) d.get(p11Var.a);
        if (p11Var2 != null) {
            p11Var2.d = p11Var.d;
        } else {
            c.add(p11Var);
            d.put(p11Var.a, p11Var);
        }
        byte b2 = 11;
        pm.r(new ud(b2));
        pm.i3(new ud(b2), 1000L);
    }
}
