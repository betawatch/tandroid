// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pr4 extends qkc {
    public static final dee h = new dee();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public pr4(boolean z) {
        this.e = z;
    }

    @Override // qkc
    public final void b() {
        if (mr4.K(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(jq4 jq4Var, boolean z) {
        if (mr4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + jq4Var);
        }
        e(jq4Var.e, z);
    }

    public final void d(String str, boolean z) {
        if (mr4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap hashMap = this.c;
        pr4 pr4Var = (pr4) hashMap.get(str);
        if (pr4Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(pr4Var.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    pr4Var.d((String) obj, true);
                }
            }
            pr4Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        ukc ukcVar = (ukc) hashMap2.get(str);
        if (ukcVar != null) {
            ukcVar.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pr4.class != obj.getClass()) {
            return false;
        }
        pr4 pr4Var = (pr4) obj;
        return this.b.equals(pr4Var.b) && this.c.equals(pr4Var.c) && this.d.equals(pr4Var.d);
    }

    public final void f(jq4 jq4Var) {
        if (this.g) {
            if (mr4.K(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(jq4Var.e) == null || !mr4.K(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + jq4Var);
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
