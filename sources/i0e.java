// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i0e {
    public final mdf a;
    public final Boolean b;
    public final nkf c;

    public /* synthetic */ i0e(dvd dvdVar) {
        this.a = (mdf) dvdVar.b;
        this.b = (Boolean) dvdVar.c;
        this.c = (nkf) dvdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i0e)) {
            return false;
        }
        i0e i0eVar = (i0e) obj;
        return fye.a(this.a, i0eVar.a) && fye.a(this.b, i0eVar.b) && fye.a(null, null) && fye.a(this.c, i0eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
