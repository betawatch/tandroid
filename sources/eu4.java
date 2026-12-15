// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class eu4 implements cu4 {
    public final /* synthetic */ fu4 a;

    public eu4(fu4 fu4Var) {
        this.a = fu4Var;
    }

    @Override // cu4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        fu4 fu4Var = this.a;
        ArrayList arrayList3 = fu4Var.n;
        if (fu4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + fu4Var.a);
        }
        if (fu4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            te0 te0Var = (te0) o40.h(1, fu4Var.d);
            fu4Var.h = te0Var;
            ArrayList arrayList4 = te0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                bt4 bt4Var = ((vu4) obj).b;
                if (bt4Var != null) {
                    bt4Var.y = true;
                }
            }
            U = fu4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(fu4.F((te0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 != null) {
                    gfc.e();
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
