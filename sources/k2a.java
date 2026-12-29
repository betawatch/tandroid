// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class k2a implements Iterable {
    public h2a a;
    public h2a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public h2a c(Object obj) {
        h2a h2aVar = this.a;
        while (h2aVar != null && !h2aVar.a.equals(obj)) {
            h2aVar = h2aVar.c;
        }
        return h2aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((g2a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof k2a)) {
            return false;
        }
        k2a k2aVar = (k2a) obj;
        if (this.d != k2aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = k2aVar.iterator();
        while (true) {
            g2a g2aVar = (g2a) it;
            if (!g2aVar.hasNext()) {
                break;
            }
            g2a g2aVar2 = (g2a) it2;
            if (!g2aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) g2aVar.next();
            Object next = g2aVar2.next();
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
        h2a c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((j2a) it.next()).a(c);
            }
        }
        h2a h2aVar = c.d;
        h2a h2aVar2 = c.c;
        if (h2aVar != null) {
            h2aVar.c = h2aVar2;
        } else {
            this.a = h2aVar2;
        }
        h2a h2aVar3 = c.c;
        if (h2aVar3 != null) {
            h2aVar3.d = h2aVar;
        } else {
            this.b = h2aVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            g2a g2aVar = (g2a) it;
            if (!g2aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) g2aVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        g2a g2aVar = new g2a(this.a, this.b, (byte) 0);
        this.c.put(g2aVar, Boolean.FALSE);
        return g2aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            g2a g2aVar = (g2a) it;
            if (!g2aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) g2aVar.next()).toString());
            if (g2aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
