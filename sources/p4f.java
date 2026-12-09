// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class p4f {
    public final f4f a;
    public final Integer b;

    public /* synthetic */ p4f(yxa yxaVar) {
        this.a = (f4f) yxaVar.b;
        this.b = (Integer) yxaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p4f)) {
            return false;
        }
        p4f p4fVar = (p4f) obj;
        return m4f.a(this.a, p4fVar.a) && m4f.a(this.b, p4fVar.b) && m4f.a(null, null) && m4f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
