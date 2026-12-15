// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class i1a implements Iterable {
    public f1a a;
    public f1a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((e1a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof i1a)) {
            return false;
        }
        i1a i1aVar = (i1a) obj;
        if (this.d != i1aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = i1aVar.iterator();
        while (true) {
            e1a e1aVar = (e1a) it;
            if (!e1aVar.hasNext()) {
                break;
            }
            e1a e1aVar2 = (e1a) it2;
            if (!e1aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) e1aVar.next();
            Object next = e1aVar2.next();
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

    public f1a h(Object obj) {
        f1a f1aVar = this.a;
        while (f1aVar != null && !f1aVar.a.equals(obj)) {
            f1aVar = f1aVar.c;
        }
        return f1aVar;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            e1a e1aVar = (e1a) it;
            if (!e1aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) e1aVar.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        f1a h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((h1a) it.next()).a(h);
            }
        }
        f1a f1aVar = h.d;
        f1a f1aVar2 = h.c;
        if (f1aVar != null) {
            f1aVar.c = f1aVar2;
        } else {
            this.a = f1aVar2;
        }
        f1a f1aVar3 = h.c;
        if (f1aVar3 != null) {
            f1aVar3.d = f1aVar;
        } else {
            this.b = f1aVar;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        e1a e1aVar = new e1a(this.a, this.b, (byte) 0);
        this.c.put(e1aVar, Boolean.FALSE);
        return e1aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            e1a e1aVar = (e1a) it;
            if (!e1aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) e1aVar.next()).toString());
            if (e1aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
