// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class iu4 extends orc {
    public static final kle h = new kle();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public iu4(boolean z) {
        this.e = z;
    }

    @Override // orc
    public final void b() {
        if (fu4.K(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(bt4 bt4Var, boolean z) {
        if (fu4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + bt4Var);
        }
        e(bt4Var.e, z);
    }

    public final void d(String str, boolean z) {
        if (fu4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap hashMap = this.c;
        iu4 iu4Var = (iu4) hashMap.get(str);
        if (iu4Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(iu4Var.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    iu4Var.d((String) obj, true);
                }
            }
            iu4Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        src srcVar = (src) hashMap2.get(str);
        if (srcVar != null) {
            srcVar.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iu4.class != obj.getClass()) {
            return false;
        }
        iu4 iu4Var = (iu4) obj;
        return this.b.equals(iu4Var.b) && this.c.equals(iu4Var.c) && this.d.equals(iu4Var.d);
    }

    public final void f(bt4 bt4Var) {
        if (this.g) {
            if (fu4.K(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(bt4Var.e) == null || !fu4.K(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + bt4Var);
        }
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
