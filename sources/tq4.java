// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tq4 implements rq4 {
    public final /* synthetic */ uq4 a;

    public tq4(uq4 uq4Var) {
        this.a = uq4Var;
    }

    @Override // rq4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        uq4 uq4Var = this.a;
        ArrayList arrayList3 = uq4Var.n;
        if (uq4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + uq4Var.a);
        }
        if (uq4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            cf0 cf0Var = (cf0) b50.g(1, uq4Var.d);
            uq4Var.h = cf0Var;
            ArrayList arrayList4 = cf0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                sp4 sp4Var = ((kr4) obj).b;
                if (sp4Var != null) {
                    sp4Var.y = true;
                }
            }
            U = uq4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(uq4.F((cf0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 != null) {
                    o7f.e();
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
