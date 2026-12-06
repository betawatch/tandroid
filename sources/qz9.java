// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class qz9 implements Iterable {
    public nz9 a;
    public nz9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((mz9) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof qz9)) {
            return false;
        }
        qz9 qz9Var = (qz9) obj;
        if (this.d != qz9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = qz9Var.iterator();
        while (true) {
            mz9 mz9Var = (mz9) it;
            if (!mz9Var.hasNext()) {
                break;
            }
            mz9 mz9Var2 = (mz9) it2;
            if (!mz9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) mz9Var.next();
            Object next = mz9Var2.next();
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

    public nz9 h(Object obj) {
        nz9 nz9Var = this.a;
        while (nz9Var != null && !nz9Var.a.equals(obj)) {
            nz9Var = nz9Var.c;
        }
        return nz9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            mz9 mz9Var = (mz9) it;
            if (!mz9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) mz9Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        nz9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((pz9) it.next()).a(h);
            }
        }
        nz9 nz9Var = h.d;
        nz9 nz9Var2 = h.c;
        if (nz9Var != null) {
            nz9Var.c = nz9Var2;
        } else {
            this.a = nz9Var2;
        }
        nz9 nz9Var3 = h.c;
        if (nz9Var3 != null) {
            nz9Var3.d = nz9Var;
        } else {
            this.b = nz9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        mz9 mz9Var = new mz9(this.a, this.b, (byte) 0);
        this.c.put(mz9Var, Boolean.FALSE);
        return mz9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            mz9 mz9Var = (mz9) it;
            if (!mz9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) mz9Var.next()).toString());
            if (mz9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
