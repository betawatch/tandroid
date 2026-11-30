// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hn5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public hn5(float f, int i, String str, String str2) {
        int i2 = rje.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hn5)) {
            return false;
        }
        hn5 hn5Var = (hn5) obj;
        return txe.a(this.a, hn5Var.a) && Float.compare(this.b, hn5Var.b) == 0 && this.c == hn5Var.c && txe.a(this.d, hn5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        uq9 uq9Var = new uq9(hn5.class.getSimpleName(), (byte) 29);
        byte b = 26;
        boolean z = false;
        uq9 uq9Var2 = new uq9(b, z);
        ((uq9) uq9Var.d).d = uq9Var2;
        uq9Var.d = uq9Var2;
        uq9Var2.c = this.a;
        uq9Var2.b = "text";
        String valueOf = String.valueOf(this.b);
        uid uidVar = new uid(b, z);
        ((uq9) uq9Var.d).d = uidVar;
        uq9Var.d = uidVar;
        uidVar.c = valueOf;
        uidVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        uid uidVar2 = new uid(b, z);
        ((uq9) uq9Var.d).d = uidVar2;
        uidVar2.c = valueOf2;
        uidVar2.b = "index";
        uq9 uq9Var3 = new uq9(b, z);
        uidVar2.d = uq9Var3;
        uq9Var.d = uq9Var3;
        uq9Var3.c = this.d;
        uq9Var3.b = "mid";
        return uq9Var.toString();
    }
}
