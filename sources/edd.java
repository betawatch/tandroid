// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class edd {
    public final to a;
    public final bb4 b;

    public /* synthetic */ edd(to toVar, bb4 bb4Var) {
        this.a = toVar;
        this.b = bb4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof edd)) {
            return false;
        }
        edd eddVar = (edd) obj;
        return q1f.a(this.a, eddVar.a) && q1f.a(this.b, eddVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        tp4 tp4Var = new tp4(this);
        tp4Var.a(this.a, "key");
        tp4Var.a(this.b, "feature");
        return tp4Var.toString();
    }
}
