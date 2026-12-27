// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o4e {
    public static final String c;
    public static final String d;
    public final i4e a;
    public final r06 b;

    static {
        String str = ufe.a;
        c = "0";
        d = "1";
    }

    public o4e(i4e i4eVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= i4eVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = i4eVar;
        this.b = r06.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o4e.class == obj.getClass()) {
            o4e o4eVar = (o4e) obj;
            if (this.a.equals(o4eVar.a) && this.b.equals(o4eVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public o4e(i4e i4eVar, int i) {
        this(i4eVar, r06.u(Integer.valueOf(i)));
    }
}
