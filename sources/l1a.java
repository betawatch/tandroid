// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class l1a implements Iterable {
    public i1a a;
    public i1a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((h1a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof l1a)) {
            return false;
        }
        l1a l1aVar = (l1a) obj;
        if (this.d != l1aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = l1aVar.iterator();
        while (true) {
            h1a h1aVar = (h1a) it;
            if (!h1aVar.hasNext()) {
                break;
            }
            h1a h1aVar2 = (h1a) it2;
            if (!h1aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) h1aVar.next();
            Object next = h1aVar2.next();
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

    public i1a h(Object obj) {
        i1a i1aVar = this.a;
        while (i1aVar != null && !i1aVar.a.equals(obj)) {
            i1aVar = i1aVar.c;
        }
        return i1aVar;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            h1a h1aVar = (h1a) it;
            if (!h1aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) h1aVar.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        i1a h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((k1a) it.next()).a(h);
            }
        }
        i1a i1aVar = h.d;
        i1a i1aVar2 = h.c;
        if (i1aVar != null) {
            i1aVar.c = i1aVar2;
        } else {
            this.a = i1aVar2;
        }
        i1a i1aVar3 = h.c;
        if (i1aVar3 != null) {
            i1aVar3.d = i1aVar;
        } else {
            this.b = i1aVar;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        h1a h1aVar = new h1a(this.a, this.b, (byte) 0);
        this.c.put(h1aVar, Boolean.FALSE);
        return h1aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            h1a h1aVar = (h1a) it;
            if (!h1aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) h1aVar.next()).toString());
            if (h1aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
