// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class et4 extends onc {
    public static final khe h = new khe();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public et4(boolean z) {
        this.e = z;
    }

    @Override // onc
    public final void b() {
        if (bt4.K(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(yr4 yr4Var, boolean z) {
        if (bt4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + yr4Var);
        }
        e(yr4Var.e, z);
    }

    public final void d(String str, boolean z) {
        if (bt4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap hashMap = this.c;
        et4 et4Var = (et4) hashMap.get(str);
        if (et4Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(et4Var.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    et4Var.d((String) obj, true);
                }
            }
            et4Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        snc sncVar = (snc) hashMap2.get(str);
        if (sncVar != null) {
            sncVar.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || et4.class != obj.getClass()) {
            return false;
        }
        et4 et4Var = (et4) obj;
        return this.b.equals(et4Var.b) && this.c.equals(et4Var.c) && this.d.equals(et4Var.d);
    }

    public final void f(yr4 yr4Var) {
        if (this.g) {
            if (bt4.K(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(yr4Var.e) == null || !bt4.K(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + yr4Var);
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
