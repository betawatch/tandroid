// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ms4 extends qmc {
    public static final mge h = new mge();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public ms4(boolean z) {
        this.e = z;
    }

    @Override // qmc
    public final void b() {
        if (js4.K(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(gr4 gr4Var, boolean z) {
        if (js4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + gr4Var);
        }
        e(gr4Var.e, z);
    }

    public final void d(String str, boolean z) {
        if (js4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap hashMap = this.c;
        ms4 ms4Var = (ms4) hashMap.get(str);
        if (ms4Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(ms4Var.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ms4Var.d((String) obj, true);
                }
            }
            ms4Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        umc umcVar = (umc) hashMap2.get(str);
        if (umcVar != null) {
            umcVar.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ms4.class != obj.getClass()) {
            return false;
        }
        ms4 ms4Var = (ms4) obj;
        return this.b.equals(ms4Var.b) && this.c.equals(ms4Var.c) && this.d.equals(ms4Var.d);
    }

    public final void f(gr4 gr4Var) {
        if (this.g) {
            if (js4.K(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(gr4Var.e) == null || !js4.K(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + gr4Var);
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
