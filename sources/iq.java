// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class iq {
    public final int a;
    public final bq b;
    public final yp c;
    public final String d;

    public iq(bq bqVar, yp ypVar, String str) {
        this.b = bqVar;
        this.c = ypVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{bqVar, ypVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iq)) {
            return false;
        }
        iq iqVar = (iq) obj;
        return lif.a(this.b, iqVar.b) && lif.a(this.c, iqVar.c) && lif.a(this.d, iqVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
