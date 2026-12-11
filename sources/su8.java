// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class su8 extends jr5 {
    public final String b;
    public final byte[] c;

    public su8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || su8.class != obj.getClass()) {
            return false;
        }
        su8 su8Var = (su8) obj;
        return this.b.equals(su8Var.b) && Arrays.equals(this.c, su8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ku2.i(527, 31, this.b);
    }

    @Override // jr5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
