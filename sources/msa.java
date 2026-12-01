// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class msa {
    public final long a;
    public final long b;
    public final int c;

    public msa(long j, int i, long j2) {
        y1f.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && msa.class == obj.getClass()) {
            msa msaVar = (msa) obj;
            if (this.a == msaVar.a && this.b == msaVar.b && this.c == msaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = mhc.a;
        Locale locale = Locale.US;
        StringBuilder o = zo8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
