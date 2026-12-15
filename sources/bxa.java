// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bxa {
    public final long a;
    public final long b;
    public final int c;

    public bxa(long j, int i, long j2) {
        k7f.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bxa.class == obj.getClass()) {
            bxa bxaVar = (bxa) obj;
            if (this.a == bxaVar.a && this.b == bxaVar.b && this.c == bxaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = nmc.a;
        Locale locale = Locale.US;
        StringBuilder o = ct8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
