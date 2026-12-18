// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a5b {
    public final long a;
    public final long b;
    public final int c;

    public a5b(long j, int i, long j2) {
        nif.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a5b.class == obj.getClass()) {
            a5b a5bVar = (a5b) obj;
            if (this.a == a5bVar.a && this.b == a5bVar.b && this.c == a5bVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = ovc.a;
        Locale locale = Locale.US;
        StringBuilder o = wz8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
