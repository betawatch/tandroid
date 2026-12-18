// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class a9a implements Iterable {
    public x8a a;
    public x8a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((w8a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof a9a)) {
            return false;
        }
        a9a a9aVar = (a9a) obj;
        if (this.d != a9aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = a9aVar.iterator();
        while (true) {
            w8a w8aVar = (w8a) it;
            if (!w8aVar.hasNext()) {
                break;
            }
            w8a w8aVar2 = (w8a) it2;
            if (!w8aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) w8aVar.next();
            Object next = w8aVar2.next();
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

    public x8a f(Object obj) {
        x8a x8aVar = this.a;
        while (x8aVar != null && !x8aVar.a.equals(obj)) {
            x8aVar = x8aVar.c;
        }
        return x8aVar;
    }

    public Object g(Object obj) {
        x8a f = f(obj);
        if (f == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((z8a) it.next()).a(f);
            }
        }
        x8a x8aVar = f.d;
        x8a x8aVar2 = f.c;
        if (x8aVar != null) {
            x8aVar.c = x8aVar2;
        } else {
            this.a = x8aVar2;
        }
        x8a x8aVar3 = f.c;
        if (x8aVar3 != null) {
            x8aVar3.d = x8aVar;
        } else {
            this.b = x8aVar;
        }
        f.c = null;
        f.d = null;
        return f.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            w8a w8aVar = (w8a) it;
            if (!w8aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) w8aVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        w8a w8aVar = new w8a(this.a, this.b, (byte) 0);
        this.c.put(w8aVar, Boolean.FALSE);
        return w8aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            w8a w8aVar = (w8a) it;
            if (!w8aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) w8aVar.next()).toString());
            if (w8aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
