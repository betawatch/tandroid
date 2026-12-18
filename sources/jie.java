// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jie {
    public final nvf a;
    public final Boolean b;
    public final o2g c;

    public /* synthetic */ jie(r2e r2eVar) {
        this.a = (nvf) r2eVar.b;
        this.b = (Boolean) r2eVar.c;
        this.c = (o2g) r2eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jie)) {
            return false;
        }
        jie jieVar = (jie) obj;
        return ghf.a(this.a, jieVar.a) && ghf.a(this.b, jieVar.b) && ghf.a(null, null) && ghf.a(this.c, jieVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
