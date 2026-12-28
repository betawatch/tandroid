// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ova {
    public final long a;
    public final long b;
    public final int c;

    public ova(long j, int i, long j2) {
        evh.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ova.class == obj.getClass()) {
            ova ovaVar = (ova) obj;
            if (this.a == ovaVar.a && this.b == ovaVar.b && this.c == ovaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = t7f.a;
        Locale locale = Locale.US;
        StringBuilder o = vs8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
