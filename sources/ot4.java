// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ot4 implements mt4 {
    public final /* synthetic */ pt4 a;

    public ot4(pt4 pt4Var) {
        this.a = pt4Var;
    }

    @Override // mt4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        pt4 pt4Var = this.a;
        ArrayList arrayList3 = pt4Var.n;
        if (pt4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + pt4Var.a);
        }
        if (pt4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            ne0 ne0Var = (ne0) f10.g(1, pt4Var.d);
            pt4Var.h = ne0Var;
            ArrayList arrayList4 = ne0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                ks4 ks4Var = ((fu4) obj).b;
                if (ks4Var != null) {
                    ks4Var.y = true;
                }
            }
            U = pt4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(pt4.F((ne0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 != null) {
                    lec.d();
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
