// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class f8e {
    public final bcf a;
    public final Boolean b;
    public final ngf c;

    public /* synthetic */ f8e(b0e b0eVar) {
        this.a = (bcf) b0eVar.b;
        this.b = (Boolean) b0eVar.c;
        this.c = (ngf) b0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f8e)) {
            return false;
        }
        f8e f8eVar = (f8e) obj;
        return p9f.a(this.a, f8eVar.a) && p9f.a(this.b, f8eVar.b) && p9f.a(null, null) && p9f.a(this.c, f8eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
