// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class mw9 implements Iterable {
    public jw9 a;
    public jw9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public jw9 c(Object obj) {
        jw9 jw9Var = this.a;
        while (jw9Var != null && !jw9Var.a.equals(obj)) {
            jw9Var = jw9Var.c;
        }
        return jw9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((iw9) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof mw9)) {
            return false;
        }
        mw9 mw9Var = (mw9) obj;
        if (this.d != mw9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = mw9Var.iterator();
        while (true) {
            iw9 iw9Var = (iw9) it;
            if (!iw9Var.hasNext()) {
                break;
            }
            iw9 iw9Var2 = (iw9) it2;
            if (!iw9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) iw9Var.next();
            Object next = iw9Var2.next();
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
        jw9 c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((lw9) it.next()).a(c);
            }
        }
        jw9 jw9Var = c.d;
        jw9 jw9Var2 = c.c;
        if (jw9Var != null) {
            jw9Var.c = jw9Var2;
        } else {
            this.a = jw9Var2;
        }
        jw9 jw9Var3 = c.c;
        if (jw9Var3 != null) {
            jw9Var3.d = jw9Var;
        } else {
            this.b = jw9Var;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            iw9 iw9Var = (iw9) it;
            if (!iw9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) iw9Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        iw9 iw9Var = new iw9(this.a, this.b, (byte) 0);
        this.c.put(iw9Var, Boolean.FALSE);
        return iw9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            iw9 iw9Var = (iw9) it;
            if (!iw9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) iw9Var.next()).toString());
            if (iw9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
