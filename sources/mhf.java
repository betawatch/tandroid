// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mhf {
    public final jhf a;
    public final Integer b;

    public /* synthetic */ mhf(vec vecVar) {
        this.a = (jhf) vecVar.b;
        this.b = (Integer) vecVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mhf)) {
            return false;
        }
        mhf mhfVar = (mhf) obj;
        return m4f.a(this.a, mhfVar.a) && m4f.a(this.b, mhfVar.b) && m4f.a(null, null) && m4f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
