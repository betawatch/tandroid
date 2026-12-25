// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uuf {
    public final ruf a;
    public final Integer b;

    public /* synthetic */ uuf(t7b t7bVar) {
        this.a = (ruf) t7bVar.b;
        this.b = (Integer) t7bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uuf)) {
            return false;
        }
        uuf uufVar = (uuf) obj;
        return lif.a(this.a, uufVar.a) && lif.a(this.b, uufVar.b) && lif.a(null, null) && lif.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
