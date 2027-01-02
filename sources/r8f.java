// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r8f {
    public static final String c;
    public static final String d;
    public final l8f a;
    public final xp5 b;

    static {
        String str = ojf.a;
        c = "0";
        d = "1";
    }

    public r8f(l8f l8fVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= l8fVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = l8fVar;
        this.b = xp5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r8f.class == obj.getClass()) {
            r8f r8fVar = (r8f) obj;
            if (this.a.equals(r8fVar.a) && this.b.equals(r8fVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public r8f(l8f l8fVar, int i) {
        this(l8fVar, xp5.u(Integer.valueOf(i)));
    }
}
