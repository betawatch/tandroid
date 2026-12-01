// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class is4 implements gs4 {
    public final /* synthetic */ js4 a;

    public is4(js4 js4Var) {
        this.a = js4Var;
    }

    @Override // gs4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        js4 js4Var = this.a;
        ArrayList arrayList3 = js4Var.n;
        if (js4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + js4Var.a);
        }
        if (js4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            ud0 ud0Var = (ud0) m00.g(1, js4Var.d);
            js4Var.h = ud0Var;
            ArrayList arrayList4 = ud0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                gr4 gr4Var = ((zs4) obj).b;
                if (gr4Var != null) {
                    gr4Var.y = true;
                }
            }
            U = js4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(js4.F((ud0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 != null) {
                    kic.d();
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
