// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
