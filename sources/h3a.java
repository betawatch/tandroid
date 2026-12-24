// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class h3a implements Iterable {
    public e3a a;
    public e3a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public e3a c(Object obj) {
        e3a e3aVar = this.a;
        while (e3aVar != null && !e3aVar.a.equals(obj)) {
            e3aVar = e3aVar.c;
        }
        return e3aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((d3a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof h3a)) {
            return false;
        }
        h3a h3aVar = (h3a) obj;
        if (this.d != h3aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = h3aVar.iterator();
        while (true) {
            d3a d3aVar = (d3a) it;
            if (!d3aVar.hasNext()) {
                break;
            }
            d3a d3aVar2 = (d3a) it2;
            if (!d3aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) d3aVar.next();
            Object next = d3aVar2.next();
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

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            d3a d3aVar = (d3a) it;
            if (!d3aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) d3aVar.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        e3a c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((g3a) it.next()).a(c);
            }
        }
        e3a e3aVar = c.d;
        e3a e3aVar2 = c.c;
        if (e3aVar != null) {
            e3aVar.c = e3aVar2;
        } else {
            this.a = e3aVar2;
        }
        e3a e3aVar3 = c.c;
        if (e3aVar3 != null) {
            e3aVar3.d = e3aVar;
        } else {
            this.b = e3aVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        d3a d3aVar = new d3a(this.a, this.b, (byte) 0);
        this.c.put(d3aVar, Boolean.FALSE);
        return d3aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            d3a d3aVar = (d3a) it;
            if (!d3aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) d3aVar.next()).toString());
            if (d3aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
