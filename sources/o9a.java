// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class o9a implements Iterable {
    public l9a a;
    public l9a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public l9a c(Object obj) {
        l9a l9aVar = this.a;
        while (l9aVar != null && !l9aVar.a.equals(obj)) {
            l9aVar = l9aVar.c;
        }
        return l9aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((k9a) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof o9a)) {
            return false;
        }
        o9a o9aVar = (o9a) obj;
        if (this.d != o9aVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = o9aVar.iterator();
        while (true) {
            k9a k9aVar = (k9a) it;
            if (!k9aVar.hasNext()) {
                break;
            }
            k9a k9aVar2 = (k9a) it2;
            if (!k9aVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) k9aVar.next();
            Object next = k9aVar2.next();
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
        l9a c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((n9a) it.next()).a(c);
            }
        }
        l9a l9aVar = c.d;
        l9a l9aVar2 = c.c;
        if (l9aVar != null) {
            l9aVar.c = l9aVar2;
        } else {
            this.a = l9aVar2;
        }
        l9a l9aVar3 = c.c;
        if (l9aVar3 != null) {
            l9aVar3.d = l9aVar;
        } else {
            this.b = l9aVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            k9a k9aVar = (k9a) it;
            if (!k9aVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) k9aVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        k9a k9aVar = new k9a(this.a, this.b, (byte) 0);
        this.c.put(k9aVar, Boolean.FALSE);
        return k9aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            k9a k9aVar = (k9a) it;
            if (!k9aVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) k9aVar.next()).toString());
            if (k9aVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
