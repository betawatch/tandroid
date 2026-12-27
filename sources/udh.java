// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class udh {
    public final rdh a;
    public final Integer b;

    public /* synthetic */ udh(m7b m7bVar) {
        this.a = (rdh) m7bVar.b;
        this.b = (Integer) m7bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof udh)) {
            return false;
        }
        udh udhVar = (udh) obj;
        return m1h.a(this.a, udhVar.a) && m1h.a(this.b, udhVar.b) && m1h.a(null, null) && m1h.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
