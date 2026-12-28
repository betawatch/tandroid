// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class r0a implements Iterable {
    public o0a a;
    public o0a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public o0a c(Object obj) {
        o0a o0aVar = this.a;
        while (o0aVar != null && !o0aVar.a.equals(obj)) {
            o0aVar = o0aVar.c;
        }
        return o0aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((n0a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof r0a)) {
            return false;
        }
        r0a r0aVar = (r0a) obj;
        if (this.d != r0aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = r0aVar.iterator();
        while (true) {
            n0a n0aVar = (n0a) it;
            if (!n0aVar.hasNext()) {
                break;
            }
            n0a n0aVar2 = (n0a) it2;
            if (!n0aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) n0aVar.next();
            Object next = n0aVar2.next();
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
        o0a c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((q0a) it.next()).a(c);
            }
        }
        o0a o0aVar = c.d;
        o0a o0aVar2 = c.c;
        if (o0aVar != null) {
            o0aVar.c = o0aVar2;
        } else {
            this.a = o0aVar2;
        }
        o0a o0aVar3 = c.c;
        if (o0aVar3 != null) {
            o0aVar3.d = o0aVar;
        } else {
            this.b = o0aVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            n0a n0aVar = (n0a) it;
            if (!n0aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) n0aVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        n0a n0aVar = new n0a(this.a, this.b, (byte) 0);
        this.c.put(n0aVar, Boolean.FALSE);
        return n0aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            n0a n0aVar = (n0a) it;
            if (!n0aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) n0aVar.next()).toString());
            if (n0aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
