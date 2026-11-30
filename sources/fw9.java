// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class fw9 implements Iterable {
    public cw9 a;
    public cw9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((bw9) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof fw9)) {
            return false;
        }
        fw9 fw9Var = (fw9) obj;
        if (this.d != fw9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = fw9Var.iterator();
        while (true) {
            bw9 bw9Var = (bw9) it;
            if (!bw9Var.hasNext()) {
                break;
            }
            bw9 bw9Var2 = (bw9) it2;
            if (!bw9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) bw9Var.next();
            Object next = bw9Var2.next();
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

    public cw9 h(Object obj) {
        cw9 cw9Var = this.a;
        while (cw9Var != null && !cw9Var.a.equals(obj)) {
            cw9Var = cw9Var.c;
        }
        return cw9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            bw9 bw9Var = (bw9) it;
            if (!bw9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) bw9Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        cw9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((ew9) it.next()).a(h);
            }
        }
        cw9 cw9Var = h.d;
        cw9 cw9Var2 = h.c;
        if (cw9Var != null) {
            cw9Var.c = cw9Var2;
        } else {
            this.a = cw9Var2;
        }
        cw9 cw9Var3 = h.c;
        if (cw9Var3 != null) {
            cw9Var3.d = cw9Var;
        } else {
            this.b = cw9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        bw9 bw9Var = new bw9(this.a, this.b, (byte) 0);
        this.c.put(bw9Var, Boolean.FALSE);
        return bw9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            bw9 bw9Var = (bw9) it;
            if (!bw9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) bw9Var.next()).toString());
            if (bw9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
