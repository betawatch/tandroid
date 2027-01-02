// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class es9 implements Iterable {
    public bs9 a;
    public bs9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public bs9 c(Object obj) {
        bs9 bs9Var = this.a;
        while (bs9Var != null && !bs9Var.a.equals(obj)) {
            bs9Var = bs9Var.c;
        }
        return bs9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((as9) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof es9)) {
            return false;
        }
        es9 es9Var = (es9) obj;
        if (this.d != es9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = es9Var.iterator();
        while (true) {
            as9 as9Var = (as9) it;
            if (!as9Var.hasNext()) {
                break;
            }
            as9 as9Var2 = (as9) it2;
            if (!as9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) as9Var.next();
            Object next = as9Var2.next();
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
        bs9 c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((ds9) it.next()).a(c);
            }
        }
        bs9 bs9Var = c.d;
        bs9 bs9Var2 = c.c;
        if (bs9Var != null) {
            bs9Var.c = bs9Var2;
        } else {
            this.a = bs9Var2;
        }
        bs9 bs9Var3 = c.c;
        if (bs9Var3 != null) {
            bs9Var3.d = bs9Var;
        } else {
            this.b = bs9Var;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            as9 as9Var = (as9) it;
            if (!as9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) as9Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        as9 as9Var = new as9(this.a, this.b, (byte) 0);
        this.c.put(as9Var, Boolean.FALSE);
        return as9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            as9 as9Var = (as9) it;
            if (!as9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) as9Var.next()).toString());
            if (as9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
