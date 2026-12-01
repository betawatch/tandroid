// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class hs4 implements fs4 {
    public final /* synthetic */ is4 a;

    public hs4(is4 is4Var) {
        this.a = is4Var;
    }

    @Override // fs4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        is4 is4Var = this.a;
        ArrayList arrayList3 = is4Var.n;
        if (is4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + is4Var.a);
        }
        if (is4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            ud0 ud0Var = (ud0) m00.g(1, is4Var.d);
            is4Var.h = ud0Var;
            ArrayList arrayList4 = ud0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                fr4 fr4Var = ((ys4) obj).b;
                if (fr4Var != null) {
                    fr4Var.y = true;
                }
            }
            U = is4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(is4.F((ud0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 != null) {
                    nic.d();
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
