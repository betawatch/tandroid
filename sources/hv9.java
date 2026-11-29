// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class hv9 implements Iterable {
    public ev9 a;
    public ev9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((dv9) r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0051, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0052, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hv9)) {
            return false;
        }
        hv9 hv9Var = (hv9) obj;
        if (this.d != hv9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = hv9Var.iterator();
        while (true) {
            dv9 dv9Var = (dv9) it;
            if (!dv9Var.hasNext()) {
                break;
            }
            dv9 dv9Var2 = (dv9) it2;
            if (!dv9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) dv9Var.next();
            Object next = dv9Var2.next();
            if (entry == null) {
                if (next != null) {
                    break;
                }
            } else if (!entry.equals(next)) {
                break;
            }
        }
        return false;
    }

    public ev9 h(Object obj) {
        ev9 ev9Var = this.a;
        while (ev9Var != null && !ev9Var.a.equals(obj)) {
            ev9Var = ev9Var.c;
        }
        return ev9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            dv9 dv9Var = (dv9) it;
            if (!dv9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) dv9Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        ev9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((gv9) it.next()).a(h);
            }
        }
        ev9 ev9Var = h.d;
        ev9 ev9Var2 = h.c;
        if (ev9Var != null) {
            ev9Var.c = ev9Var2;
        } else {
            this.a = ev9Var2;
        }
        ev9 ev9Var3 = h.c;
        if (ev9Var3 != null) {
            ev9Var3.d = ev9Var;
        } else {
            this.b = ev9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        dv9 dv9Var = new dv9(this.a, this.b, (byte) 0);
        this.c.put(dv9Var, Boolean.FALSE);
        return dv9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            dv9 dv9Var = (dv9) it;
            if (!dv9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) dv9Var.next()).toString());
            if (dv9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
