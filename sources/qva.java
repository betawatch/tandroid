// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qva {
    public final long a;
    public final long b;
    public final int c;

    public qva(long j, int i, long j2) {
        g5f.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qva.class == obj.getClass()) {
            qva qvaVar = (qva) obj;
            if (this.a == qvaVar.a && this.b == qvaVar.b && this.c == qvaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = nkc.a;
        Locale locale = Locale.US;
        StringBuilder o = zr8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
