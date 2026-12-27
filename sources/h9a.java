// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class h9a implements Iterable {
    public e9a a;
    public e9a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public e9a c(Object obj) {
        e9a e9aVar = this.a;
        while (e9aVar != null && !e9aVar.a.equals(obj)) {
            e9aVar = e9aVar.c;
        }
        return e9aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((d9a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof h9a)) {
            return false;
        }
        h9a h9aVar = (h9a) obj;
        if (this.d != h9aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = h9aVar.iterator();
        while (true) {
            d9a d9aVar = (d9a) it;
            if (!d9aVar.hasNext()) {
                break;
            }
            d9a d9aVar2 = (d9a) it2;
            if (!d9aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) d9aVar.next();
            Object next = d9aVar2.next();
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
        e9a c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((g9a) it.next()).a(c);
            }
        }
        e9a e9aVar = c.d;
        e9a e9aVar2 = c.c;
        if (e9aVar != null) {
            e9aVar.c = e9aVar2;
        } else {
            this.a = e9aVar2;
        }
        e9a e9aVar3 = c.c;
        if (e9aVar3 != null) {
            e9aVar3.d = e9aVar;
        } else {
            this.b = e9aVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            d9a d9aVar = (d9a) it;
            if (!d9aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) d9aVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        d9a d9aVar = new d9a(this.a, this.b, (byte) 0);
        this.c.put(d9aVar, Boolean.FALSE);
        return d9aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            d9a d9aVar = (d9a) it;
            if (!d9aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) d9aVar.next()).toString());
            if (d9aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
