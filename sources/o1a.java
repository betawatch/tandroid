// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class o1a implements Iterable {
    public l1a a;
    public l1a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((k1a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof o1a)) {
            return false;
        }
        o1a o1aVar = (o1a) obj;
        if (this.d != o1aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = o1aVar.iterator();
        while (true) {
            k1a k1aVar = (k1a) it;
            if (!k1aVar.hasNext()) {
                break;
            }
            k1a k1aVar2 = (k1a) it2;
            if (!k1aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) k1aVar.next();
            Object next = k1aVar2.next();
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

    public l1a h(Object obj) {
        l1a l1aVar = this.a;
        while (l1aVar != null && !l1aVar.a.equals(obj)) {
            l1aVar = l1aVar.c;
        }
        return l1aVar;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            k1a k1aVar = (k1a) it;
            if (!k1aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) k1aVar.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        l1a h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((n1a) it.next()).a(h);
            }
        }
        l1a l1aVar = h.d;
        l1a l1aVar2 = h.c;
        if (l1aVar != null) {
            l1aVar.c = l1aVar2;
        } else {
            this.a = l1aVar2;
        }
        l1a l1aVar3 = h.c;
        if (l1aVar3 != null) {
            l1aVar3.d = l1aVar;
        } else {
            this.b = l1aVar;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        k1a k1aVar = new k1a(this.a, this.b, (byte) 0);
        this.c.put(k1aVar, Boolean.FALSE);
        return k1aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            k1a k1aVar = (k1a) it;
            if (!k1aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) k1aVar.next()).toString());
            if (k1aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
