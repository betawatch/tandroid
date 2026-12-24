// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class smf {
    public final pmf a;
    public final Integer b;

    public /* synthetic */ smf(zob zobVar) {
        this.a = (pmf) zobVar.b;
        this.b = (Integer) zobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof smf)) {
            return false;
        }
        smf smfVar = (smf) obj;
        return o9f.a(this.a, smfVar.a) && o9f.a(this.b, smfVar.b) && o9f.a(null, null) && o9f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
