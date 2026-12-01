// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ui0 extends xo5 {
    public final byte[] b;

    public ui0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ui0.class != obj.getClass()) {
            return false;
        }
        ui0 ui0Var = (ui0) obj;
        return this.a.equals(ui0Var.a) && Arrays.equals(this.b, ui0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + et2.j(527, 31, this.a);
    }
}
