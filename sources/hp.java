// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hp {
    public final int a;
    public final ap b;
    public final xo c;
    public final String d;

    public hp(ap apVar, xo xoVar, String str) {
        this.b = apVar;
        this.c = xoVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{apVar, xoVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hp)) {
            return false;
        }
        hp hpVar = (hp) obj;
        return fye.a(this.b, hpVar.b) && fye.a(this.c, hpVar.c) && fye.a(this.d, hpVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
