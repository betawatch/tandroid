// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class iqa {
    public final long a;
    public final long b;
    public final int c;

    public iqa(long j, int i, long j2) {
        kze.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && iqa.class == obj.getClass()) {
            iqa iqaVar = (iqa) obj;
            if (this.a == iqaVar.a && this.b == iqaVar.b && this.c == iqaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = ifc.a;
        Locale locale = Locale.US;
        StringBuilder o = um8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
