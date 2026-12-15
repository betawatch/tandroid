// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sv8 extends es5 {
    public final String b;
    public final byte[] c;

    public sv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sv8.class != obj.getClass()) {
            return false;
        }
        sv8 sv8Var = (sv8) obj;
        return this.b.equals(sv8Var.b) && Arrays.equals(this.c, sv8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + zu2.h(527, 31, this.b);
    }

    @Override // es5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
