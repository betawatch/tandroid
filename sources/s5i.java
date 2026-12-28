// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s5i {
    public final p5i a;
    public final Integer b;

    public /* synthetic */ s5i(uyh uyhVar) {
        this.a = (p5i) uyhVar.a;
        this.b = (Integer) uyhVar.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s5i)) {
            return false;
        }
        s5i s5iVar = (s5i) obj;
        return tth.a(this.a, s5iVar.a) && tth.a(this.b, s5iVar.b) && tth.a(null, null) && tth.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
