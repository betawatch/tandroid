// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class r2e {
    public final l6f a;
    public final Boolean b;
    public final yaf c;

    public /* synthetic */ r2e(r0e r0eVar) {
        this.a = (l6f) r0eVar.b;
        this.b = (Boolean) r0eVar.c;
        this.c = (yaf) r0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r2e)) {
            return false;
        }
        r2e r2eVar = (r2e) obj;
        return d4f.a(this.a, r2eVar.a) && d4f.a(this.b, r2eVar.b) && d4f.a(null, null) && d4f.a(this.c, r2eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
