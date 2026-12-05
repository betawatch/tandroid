// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class fz9 implements Iterable {
    public cz9 a;
    public cz9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((bz9) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof fz9)) {
            return false;
        }
        fz9 fz9Var = (fz9) obj;
        if (this.d != fz9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = fz9Var.iterator();
        while (true) {
            bz9 bz9Var = (bz9) it;
            if (!bz9Var.hasNext()) {
                break;
            }
            bz9 bz9Var2 = (bz9) it2;
            if (!bz9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) bz9Var.next();
            Object next = bz9Var2.next();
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

    public cz9 h(Object obj) {
        cz9 cz9Var = this.a;
        while (cz9Var != null && !cz9Var.a.equals(obj)) {
            cz9Var = cz9Var.c;
        }
        return cz9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            bz9 bz9Var = (bz9) it;
            if (!bz9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) bz9Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        cz9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((ez9) it.next()).a(h);
            }
        }
        cz9 cz9Var = h.d;
        cz9 cz9Var2 = h.c;
        if (cz9Var != null) {
            cz9Var.c = cz9Var2;
        } else {
            this.a = cz9Var2;
        }
        cz9 cz9Var3 = h.c;
        if (cz9Var3 != null) {
            cz9Var3.d = cz9Var;
        } else {
            this.b = cz9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        bz9 bz9Var = new bz9(this.a, this.b, (byte) 0);
        this.c.put(bz9Var, Boolean.FALSE);
        return bz9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            bz9 bz9Var = (bz9) it;
            if (!bz9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) bz9Var.next()).toString());
            if (bz9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
