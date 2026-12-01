// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
