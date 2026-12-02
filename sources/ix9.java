// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class ix9 implements Iterable {
    public fx9 a;
    public fx9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((ex9) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof ix9)) {
            return false;
        }
        ix9 ix9Var = (ix9) obj;
        if (this.d != ix9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = ix9Var.iterator();
        while (true) {
            ex9 ex9Var = (ex9) it;
            if (!ex9Var.hasNext()) {
                break;
            }
            ex9 ex9Var2 = (ex9) it2;
            if (!ex9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) ex9Var.next();
            Object next = ex9Var2.next();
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

    public fx9 h(Object obj) {
        fx9 fx9Var = this.a;
        while (fx9Var != null && !fx9Var.a.equals(obj)) {
            fx9Var = fx9Var.c;
        }
        return fx9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            ex9 ex9Var = (ex9) it;
            if (!ex9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) ex9Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        fx9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((hx9) it.next()).a(h);
            }
        }
        fx9 fx9Var = h.d;
        fx9 fx9Var2 = h.c;
        if (fx9Var != null) {
            fx9Var.c = fx9Var2;
        } else {
            this.a = fx9Var2;
        }
        fx9 fx9Var3 = h.c;
        if (fx9Var3 != null) {
            fx9Var3.d = fx9Var;
        } else {
            this.b = fx9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ex9 ex9Var = new ex9(this.a, this.b, (byte) 0);
        this.c.put(ex9Var, Boolean.FALSE);
        return ex9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ex9 ex9Var = (ex9) it;
            if (!ex9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) ex9Var.next()).toString());
            if (ex9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
