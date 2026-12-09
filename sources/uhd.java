// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uhd implements wo {
    public static final uhd c;
    public final boolean a;
    public final String b;

    static {
        vec vecVar = new vec((byte) 10, false);
        vecVar.b = Boolean.FALSE;
        c = new uhd(vecVar);
    }

    public uhd(vec vecVar) {
        this.a = ((Boolean) vecVar.b).booleanValue();
        this.b = (String) vecVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uhd)) {
            return false;
        }
        uhd uhdVar = (uhd) obj;
        return m4f.a(null, null) && this.a == uhdVar.a && m4f.a(this.b, uhdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
