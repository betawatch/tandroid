// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q6b {
    public final long a;
    public final long b;
    public final int c;

    public q6b(long j, int i, long j2) {
        i4h.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q6b.class == obj.getClass()) {
            q6b q6bVar = (q6b) obj;
            if (this.a == q6bVar.a && this.b == q6bVar.b && this.c == q6bVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = ghe.a;
        Locale locale = Locale.US;
        StringBuilder o = g19.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
