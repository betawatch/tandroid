// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lac {
    public static final String c;
    public static final String d;
    public final fac a;
    public final cu5 b;

    static {
        String str = wkc.a;
        c = "0";
        d = "1";
    }

    public lac(fac facVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= facVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = facVar;
        this.b = cu5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lac.class == obj.getClass()) {
            lac lacVar = (lac) obj;
            if (this.a.equals(lacVar.a) && this.b.equals(lacVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public lac(fac facVar, int i) {
        this(facVar, cu5.u(Integer.valueOf(i)));
    }
}
