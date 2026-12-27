// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q2g {
    public final rfh a;
    public final Boolean b;
    public final rmh c;

    public /* synthetic */ q2g(ymf ymfVar) {
        this.a = (rfh) ymfVar.b;
        this.b = (Boolean) ymfVar.c;
        this.c = (rmh) ymfVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q2g)) {
            return false;
        }
        q2g q2gVar = (q2g) obj;
        return m1h.a(this.a, q2gVar.a) && m1h.a(this.b, q2gVar.b) && m1h.a(null, null) && m1h.a(this.c, q2gVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
