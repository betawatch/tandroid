// default package

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ddd {
    public final uo a;
    public final bb4 b;

    public /* synthetic */ ddd(uo uoVar, bb4 bb4Var) {
        this.a = uoVar;
        this.b = bb4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ddd)) {
            return false;
        }
        ddd dddVar = (ddd) obj;
        return p1f.a(this.a, dddVar.a) && p1f.a(this.b, dddVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        up4 up4Var = new up4(this);
        up4Var.a(this.a, "key");
        up4Var.a(this.b, "feature");
        return up4Var.toString();
    }
}
