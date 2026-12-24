// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lbe {
    public final oof a;
    public final Boolean b;
    public final qvf c;

    public /* synthetic */ lbe(b0e b0eVar) {
        this.a = (oof) b0eVar.b;
        this.b = (Boolean) b0eVar.c;
        this.c = (qvf) b0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lbe)) {
            return false;
        }
        lbe lbeVar = (lbe) obj;
        return o9f.a(this.a, lbeVar.a) && o9f.a(this.b, lbeVar.b) && o9f.a(null, null) && o9f.a(this.c, lbeVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
