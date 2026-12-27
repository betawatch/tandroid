// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dz4 extends ime {
    public static final vt7 h = new vt7();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public dz4(boolean z) {
        this.e = z;
    }

    @Override // ime
    public final void b() {
        if (az4.K(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(xx4 xx4Var, boolean z) {
        if (az4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + xx4Var);
        }
        e(xx4Var.e, z);
    }

    public final void d(String str, boolean z) {
        if (az4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap hashMap = this.c;
        dz4 dz4Var = (dz4) hashMap.get(str);
        if (dz4Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(dz4Var.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    dz4Var.d((String) obj, true);
                }
            }
            dz4Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        nme nmeVar = (nme) hashMap2.get(str);
        if (nmeVar != null) {
            nmeVar.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dz4.class != obj.getClass()) {
            return false;
        }
        dz4 dz4Var = (dz4) obj;
        return this.b.equals(dz4Var.b) && this.c.equals(dz4Var.c) && this.d.equals(dz4Var.d);
    }

    public final void f(xx4 xx4Var) {
        if (this.g) {
            if (az4.K(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(xx4Var.e) == null || !az4.K(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + xx4Var);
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
