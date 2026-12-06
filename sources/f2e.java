// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f2e {
    public final a6f a;
    public final Boolean b;
    public final naf c;

    public /* synthetic */ f2e(g0e g0eVar) {
        this.a = (a6f) g0eVar.b;
        this.b = (Boolean) g0eVar.c;
        this.c = (naf) g0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f2e)) {
            return false;
        }
        f2e f2eVar = (f2e) obj;
        return o3f.a(this.a, f2eVar.a) && o3f.a(this.b, f2eVar.b) && o3f.a(null, null) && o3f.a(this.c, f2eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
