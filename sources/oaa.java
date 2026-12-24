// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class oaa implements Iterable {
    public laa a;
    public laa b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public laa c(Object obj) {
        laa laaVar = this.a;
        while (laaVar != null && !laaVar.a.equals(obj)) {
            laaVar = laaVar.c;
        }
        return laaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((kaa) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof oaa)) {
            return false;
        }
        oaa oaaVar = (oaa) obj;
        if (this.d != oaaVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = oaaVar.iterator();
        while (true) {
            kaa kaaVar = (kaa) it;
            if (!kaaVar.hasNext()) {
                break;
            }
            kaa kaaVar2 = (kaa) it2;
            if (!kaaVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) kaaVar.next();
            Object next = kaaVar2.next();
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
        laa c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((naa) it.next()).a(c);
            }
        }
        laa laaVar = c.d;
        laa laaVar2 = c.c;
        if (laaVar != null) {
            laaVar.c = laaVar2;
        } else {
            this.a = laaVar2;
        }
        laa laaVar3 = c.c;
        if (laaVar3 != null) {
            laaVar3.d = laaVar;
        } else {
            this.b = laaVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            kaa kaaVar = (kaa) it;
            if (!kaaVar.hasNext()) {
                return i;
            }
            i += ((Map.Entry) kaaVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        kaa kaaVar = new kaa(this.a, this.b, (byte) 0);
        this.c.put(kaaVar, Boolean.FALSE);
        return kaaVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            kaa kaaVar = (kaa) it;
            if (!kaaVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) kaaVar.next()).toString());
            if (kaaVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
