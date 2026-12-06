// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class v3f {
    public final l3f a;
    public final Integer b;

    public /* synthetic */ v3f(cxa cxaVar) {
        this.a = (l3f) cxaVar.b;
        this.b = (Integer) cxaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v3f)) {
            return false;
        }
        v3f v3fVar = (v3f) obj;
        return o3f.a(this.a, v3fVar.a) && o3f.a(this.b, v3fVar.b) && o3f.a(null, null) && o3f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
