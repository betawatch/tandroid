// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r5b {
    public final long a;
    public final long b;
    public final int c;

    public r5b(long j, int i, long j2) {
        v2h.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r5b.class == obj.getClass()) {
            r5b r5bVar = (r5b) obj;
            if (this.a == r5bVar.a && this.b == r5bVar.b && this.c == r5bVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = ufe.a;
        Locale locale = Locale.US;
        StringBuilder o = g09.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
