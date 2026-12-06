// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class l5e {
    public final pif a;
    public final Boolean b;
    public final qpf c;

    public /* synthetic */ l5e(g0e g0eVar) {
        this.a = (pif) g0eVar.b;
        this.b = (Boolean) g0eVar.c;
        this.c = (qpf) g0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l5e)) {
            return false;
        }
        l5e l5eVar = (l5e) obj;
        return o3f.a(this.a, l5eVar.a) && o3f.a(this.b, l5eVar.b) && o3f.a(null, null) && o3f.a(this.c, l5eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
