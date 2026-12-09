// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class l0a implements Iterable {
    public i0a a;
    public i0a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((h0a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof l0a)) {
            return false;
        }
        l0a l0aVar = (l0a) obj;
        if (this.d != l0aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = l0aVar.iterator();
        while (true) {
            h0a h0aVar = (h0a) it;
            if (!h0aVar.hasNext()) {
                break;
            }
            h0a h0aVar2 = (h0a) it2;
            if (!h0aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) h0aVar.next();
            Object next = h0aVar2.next();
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

    public i0a h(Object obj) {
        i0a i0aVar = this.a;
        while (i0aVar != null && !i0aVar.a.equals(obj)) {
            i0aVar = i0aVar.c;
        }
        return i0aVar;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            h0a h0aVar = (h0a) it;
            if (!h0aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) h0aVar.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        i0a h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((k0a) it.next()).a(h);
            }
        }
        i0a i0aVar = h.d;
        i0a i0aVar2 = h.c;
        if (i0aVar != null) {
            i0aVar.c = i0aVar2;
        } else {
            this.a = i0aVar2;
        }
        i0a i0aVar3 = h.c;
        if (i0aVar3 != null) {
            i0aVar3.d = i0aVar;
        } else {
            this.b = i0aVar;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        h0a h0aVar = new h0a(this.a, this.b, (byte) 0);
        this.c.put(h0aVar, Boolean.FALSE);
        return h0aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            h0a h0aVar = (h0a) it;
            if (!h0aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) h0aVar.next()).toString());
            if (h0aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
