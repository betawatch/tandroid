// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bv4 implements zu4 {
    public final /* synthetic */ cv4 a;

    public bv4(cv4 cv4Var) {
        this.a = cv4Var;
    }

    @Override // zu4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        cv4 cv4Var = this.a;
        ArrayList arrayList3 = cv4Var.n;
        if (cv4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + cv4Var.a);
        }
        if (cv4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            jf0 jf0Var = (jf0) h50.g(1, cv4Var.d);
            cv4Var.h = jf0Var;
            ArrayList arrayList4 = jf0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                au4 au4Var = ((sv4) obj).b;
                if (au4Var != null) {
                    au4Var.y = true;
                }
            }
            U = cv4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(cv4.F((jf0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 != null) {
                    cze.e();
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
