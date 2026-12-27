// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class gaa implements Iterable {
    public daa a;
    public daa b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public daa c(Object obj) {
        daa daaVar = this.a;
        while (daaVar != null && !daaVar.a.equals(obj)) {
            daaVar = daaVar.c;
        }
        return daaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((caa) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof gaa)) {
            return false;
        }
        gaa gaaVar = (gaa) obj;
        if (this.d != gaaVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = gaaVar.iterator();
        while (true) {
            caa caaVar = (caa) it;
            if (!caaVar.hasNext()) {
                break;
            }
            caa caaVar2 = (caa) it2;
            if (!caaVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) caaVar.next();
            Object next = caaVar2.next();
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

    public Object g(Object obj) {
        daa c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((faa) it.next()).a(c);
            }
        }
        daa daaVar = c.d;
        daa daaVar2 = c.c;
        if (daaVar != null) {
            daaVar.c = daaVar2;
        } else {
            this.a = daaVar2;
        }
        daa daaVar3 = c.c;
        if (daaVar3 != null) {
            daaVar3.d = daaVar;
        } else {
            this.b = daaVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            caa caaVar = (caa) it;
            if (!caaVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) caaVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        caa caaVar = new caa(this.a, this.b, (byte) 0);
        this.c.put(caaVar, Boolean.FALSE);
        return caaVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            caa caaVar = (caa) it;
            if (!caaVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) caaVar.next()).toString());
            if (caaVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
