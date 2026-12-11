// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class c0a implements Iterable {
    public zz9 a;
    public zz9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((yz9) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof c0a)) {
            return false;
        }
        c0a c0aVar = (c0a) obj;
        if (this.d != c0aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c0aVar.iterator();
        while (true) {
            yz9 yz9Var = (yz9) it;
            if (!yz9Var.hasNext()) {
                break;
            }
            yz9 yz9Var2 = (yz9) it2;
            if (!yz9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) yz9Var.next();
            Object next = yz9Var2.next();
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

    public zz9 h(Object obj) {
        zz9 zz9Var = this.a;
        while (zz9Var != null && !zz9Var.a.equals(obj)) {
            zz9Var = zz9Var.c;
        }
        return zz9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            yz9 yz9Var = (yz9) it;
            if (!yz9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) yz9Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        zz9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((b0a) it.next()).a(h);
            }
        }
        zz9 zz9Var = h.d;
        zz9 zz9Var2 = h.c;
        if (zz9Var != null) {
            zz9Var.c = zz9Var2;
        } else {
            this.a = zz9Var2;
        }
        zz9 zz9Var3 = h.c;
        if (zz9Var3 != null) {
            zz9Var3.d = zz9Var;
        } else {
            this.b = zz9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        yz9 yz9Var = new yz9(this.a, this.b, (byte) 0);
        this.c.put(yz9Var, Boolean.FALSE);
        return yz9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            yz9 yz9Var = (yz9) it;
            if (!yz9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) yz9Var.next()).toString());
            if (yz9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
