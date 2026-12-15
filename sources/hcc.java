// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hcc {
    public static final String c;
    public static final String d;
    public final bcc a;
    public final zu5 b;

    static {
        String str = pmc.a;
        c = "0";
        d = "1";
    }

    public hcc(bcc bccVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= bccVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = bccVar;
        this.b = zu5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hcc.class == obj.getClass()) {
            hcc hccVar = (hcc) obj;
            if (this.a.equals(hccVar.a) && this.b.equals(hccVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public hcc(bcc bccVar, int i) {
        this(bccVar, zu5.u(Integer.valueOf(i)));
    }
}
