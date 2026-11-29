// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cxd {
    public final y0f a;
    public final Boolean b;
    public final k5f c;

    public /* synthetic */ cxd(dvd dvdVar) {
        this.a = (y0f) dvdVar.b;
        this.b = (Boolean) dvdVar.c;
        this.c = (k5f) dvdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cxd)) {
            return false;
        }
        cxd cxdVar = (cxd) obj;
        return fye.a(this.a, cxdVar.a) && fye.a(this.b, cxdVar.b) && fye.a(null, null) && fye.a(this.c, cxdVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
