// default package

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class p4h {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(yjf yjfVar) {
        boolean z;
        if (yjfVar == null || b) {
            z = false;
        } else {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(yjfVar);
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

    public static void c(u11 u11Var) {
        if (u11Var == null || u11Var.d == null) {
            return;
        }
        b();
        u11 u11Var2 = (u11) d.get(u11Var.a);
        if (u11Var2 != null) {
            u11Var2.d = u11Var.d;
        } else {
            c.add(u11Var);
            d.put(u11Var.a, u11Var);
        }
        byte b2 = 11;
        pm.r(new ud(b2));
        pm.i3(new ud(b2), 1000L);
    }
}
