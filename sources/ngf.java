// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ngf {
    public final kgf a;
    public final Integer b;

    public /* synthetic */ ngf(dkb dkbVar) {
        this.a = (kgf) dkbVar.b;
        this.b = (Integer) dkbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ngf)) {
            return false;
        }
        ngf ngfVar = (ngf) obj;
        return k3f.a(this.a, ngfVar.a) && k3f.a(this.b, ngfVar.b) && k3f.a(null, null) && k3f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
