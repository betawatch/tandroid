// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class r2e {
    public final vff a;
    public final Boolean b;
    public final wmf c;

    public /* synthetic */ r2e(nxd nxdVar) {
        this.a = (vff) nxdVar.b;
        this.b = (Boolean) nxdVar.c;
        this.c = (wmf) nxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r2e)) {
            return false;
        }
        r2e r2eVar = (r2e) obj;
        return s0f.a(this.a, r2eVar.a) && s0f.a(this.b, r2eVar.b) && s0f.a(null, null) && s0f.a(this.c, r2eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
