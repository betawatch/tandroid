// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rua {
    public final long a;
    public final long b;
    public final int c;

    public rua(long j, int i, long j2) {
        q4f.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rua.class == obj.getClass()) {
            rua ruaVar = (rua) obj;
            if (this.a == ruaVar.a && this.b == ruaVar.b && this.c == ruaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = wjc.a;
        Locale locale = Locale.US;
        StringBuilder o = xq8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
