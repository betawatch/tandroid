// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gz4 implements ez4 {
    public final /* synthetic */ hz4 a;

    public gz4(hz4 hz4Var) {
        this.a = hz4Var;
    }

    @Override // ez4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        hz4 hz4Var = this.a;
        ArrayList arrayList3 = hz4Var.n;
        if (hz4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + hz4Var.a);
        }
        if (hz4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            eg0 eg0Var = (eg0) y50.g(1, hz4Var.d);
            hz4Var.h = eg0Var;
            ArrayList arrayList4 = eg0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                ey4 ey4Var = ((xz4) obj).b;
                if (ey4Var != null) {
                    ey4Var.y = true;
                }
            }
            U = hz4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(hz4.F((eg0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 != null) {
                    w5c.o();
                    return false;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        return U;
    }
}
