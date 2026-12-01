// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lsa {
    public final long a;
    public final long b;
    public final int c;

    public lsa(long j, int i, long j2) {
        x1f.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lsa.class == obj.getClass()) {
            lsa lsaVar = (lsa) obj;
            if (this.a == lsaVar.a && this.b == lsaVar.b && this.c == lsaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = jhc.a;
        Locale locale = Locale.US;
        StringBuilder o = yo8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
