// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ged implements vn {
    public static final ged c;
    public final boolean a;
    public final String b;

    static {
        pob pobVar = new pob((byte) 9, false);
        pobVar.b = Boolean.FALSE;
        c = new ged(pobVar);
    }

    public ged(pob pobVar) {
        this.a = ((Boolean) pobVar.b).booleanValue();
        this.b = (String) pobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ged)) {
            return false;
        }
        ged gedVar = (ged) obj;
        return r0f.a(null, null) && this.a == gedVar.a && r0f.a(this.b, gedVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
