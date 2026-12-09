// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ssd implements Serializable {
    public final Object a;

    public ssd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ssd) {
            return mef.a(this.a, ((ssd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return bh4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
