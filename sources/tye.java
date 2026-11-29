// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tye {
    public final jye a;
    public final Integer b;

    public /* synthetic */ tye(ufb ufbVar) {
        this.a = (jye) ufbVar.b;
        this.b = (Integer) ufbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tye)) {
            return false;
        }
        tye tyeVar = (tye) obj;
        return fye.a(this.a, tyeVar.a) && fye.a(this.b, tyeVar.b) && fye.a(null, null) && fye.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
