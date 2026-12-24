// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dza {
    public final long a;
    public final long b;
    public final int c;

    public dza(long j, int i, long j2) {
        uaf.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dza.class == obj.getClass()) {
            dza dzaVar = (dza) obj;
            if (this.a == dzaVar.a && this.b == dzaVar.b && this.c == dzaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = spc.a;
        Locale locale = Locale.US;
        StringBuilder o = vu8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
