// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tgf {
    public final qgf a;
    public final Integer b;

    public /* synthetic */ tgf(bec becVar) {
        this.a = (qgf) becVar.b;
        this.b = (Integer) becVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tgf)) {
            return false;
        }
        tgf tgfVar = (tgf) obj;
        return o3f.a(this.a, tgfVar.a) && o3f.a(this.b, tgfVar.b) && o3f.a(null, null) && o3f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
