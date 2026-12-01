// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class hx9 implements Iterable {
    public ex9 a;
    public ex9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((dx9) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof hx9)) {
            return false;
        }
        hx9 hx9Var = (hx9) obj;
        if (this.d != hx9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = hx9Var.iterator();
        while (true) {
            dx9 dx9Var = (dx9) it;
            if (!dx9Var.hasNext()) {
                break;
            }
            dx9 dx9Var2 = (dx9) it2;
            if (!dx9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) dx9Var.next();
            Object next = dx9Var2.next();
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

    public ex9 h(Object obj) {
        ex9 ex9Var = this.a;
        while (ex9Var != null && !ex9Var.a.equals(obj)) {
            ex9Var = ex9Var.c;
        }
        return ex9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            dx9 dx9Var = (dx9) it;
            if (!dx9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) dx9Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        ex9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((gx9) it.next()).a(h);
            }
        }
        ex9 ex9Var = h.d;
        ex9 ex9Var2 = h.c;
        if (ex9Var != null) {
            ex9Var.c = ex9Var2;
        } else {
            this.a = ex9Var2;
        }
        ex9 ex9Var3 = h.c;
        if (ex9Var3 != null) {
            ex9Var3.d = ex9Var;
        } else {
            this.b = ex9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        dx9 dx9Var = new dx9(this.a, this.b, (byte) 0);
        this.c.put(dx9Var, Boolean.FALSE);
        return dx9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            dx9 dx9Var = (dx9) it;
            if (!dx9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) dx9Var.next()).toString());
            if (dx9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
