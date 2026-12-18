// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cfe {
    public final zif a;
    public final Boolean b;
    public final knf c;

    public /* synthetic */ cfe(r2e r2eVar) {
        this.a = (zif) r2eVar.b;
        this.b = (Boolean) r2eVar.c;
        this.c = (knf) r2eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cfe)) {
            return false;
        }
        cfe cfeVar = (cfe) obj;
        return ghf.a(this.a, cfeVar.a) && ghf.a(this.b, cfeVar.b) && ghf.a(null, null) && ghf.a(this.c, cfeVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
