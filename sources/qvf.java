// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qvf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ qvf(ko2 ko2Var) {
        this.a = (Boolean) ko2Var.b;
        this.b = (Boolean) ko2Var.c;
        this.c = (Boolean) ko2Var.d;
        this.d = (Boolean) ko2Var.e;
        this.e = (Boolean) ko2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qvf)) {
            return false;
        }
        qvf qvfVar = (qvf) obj;
        return p9f.a(this.a, qvfVar.a) && p9f.a(this.b, qvfVar.b) && p9f.a(this.c, qvfVar.c) && p9f.a(this.d, qvfVar.d) && p9f.a(this.e, qvfVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
