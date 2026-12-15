// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class m1a implements Iterable {
    public j1a a;
    public j1a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((i1a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof m1a)) {
            return false;
        }
        m1a m1aVar = (m1a) obj;
        if (this.d != m1aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = m1aVar.iterator();
        while (true) {
            i1a i1aVar = (i1a) it;
            if (!i1aVar.hasNext()) {
                break;
            }
            i1a i1aVar2 = (i1a) it2;
            if (!i1aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) i1aVar.next();
            Object next = i1aVar2.next();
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

    public j1a h(Object obj) {
        j1a j1aVar = this.a;
        while (j1aVar != null && !j1aVar.a.equals(obj)) {
            j1aVar = j1aVar.c;
        }
        return j1aVar;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            i1a i1aVar = (i1a) it;
            if (!i1aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) i1aVar.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        j1a h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((l1a) it.next()).a(h);
            }
        }
        j1a j1aVar = h.d;
        j1a j1aVar2 = h.c;
        if (j1aVar != null) {
            j1aVar.c = j1aVar2;
        } else {
            this.a = j1aVar2;
        }
        j1a j1aVar3 = h.c;
        if (j1aVar3 != null) {
            j1aVar3.d = j1aVar;
        } else {
            this.b = j1aVar;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        i1a i1aVar = new i1a(this.a, this.b, (byte) 0);
        this.c.put(i1aVar, Boolean.FALSE);
        return i1aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            i1a i1aVar = (i1a) it;
            if (!i1aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) i1aVar.next()).toString());
            if (i1aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
