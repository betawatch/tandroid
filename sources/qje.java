// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qje {
    public final rwf a;
    public final Boolean b;
    public final r3g c;

    public /* synthetic */ qje(x3e x3eVar) {
        this.a = (rwf) x3eVar.b;
        this.b = (Boolean) x3eVar.c;
        this.c = (r3g) x3eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qje)) {
            return false;
        }
        qje qjeVar = (qje) obj;
        return lif.a(this.a, qjeVar.a) && lif.a(this.b, qjeVar.b) && lif.a(null, null) && lif.a(this.c, qjeVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
