// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        return o9f.a(this.a, qvfVar.a) && o9f.a(this.b, qvfVar.b) && o9f.a(this.c, qvfVar.c) && o9f.a(this.d, qvfVar.d) && o9f.a(this.e, qvfVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
