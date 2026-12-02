// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ui0 extends wo5 {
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
