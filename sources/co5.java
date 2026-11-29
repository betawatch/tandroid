// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class co5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public co5(float f, int i, String str, String str2) {
        int i2 = eke.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof co5)) {
            return false;
        }
        co5 co5Var = (co5) obj;
        return fye.a(this.a, co5Var.a) && Float.compare(this.b, co5Var.b) == 0 && this.c == co5Var.c && fye.a(this.d, co5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        boolean z = false;
        dvd dvdVar = new dvd(co5.class.getSimpleName(), (byte) 0);
        byte b = 27;
        gq9 gq9Var = new gq9(b, z);
        ((gq9) dvdVar.d).d = gq9Var;
        dvdVar.d = gq9Var;
        gq9Var.c = this.a;
        gq9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        gjd gjdVar = new gjd(b, z);
        ((gq9) dvdVar.d).d = gjdVar;
        dvdVar.d = gjdVar;
        gjdVar.c = valueOf;
        gjdVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        gjd gjdVar2 = new gjd(b, z);
        ((gq9) dvdVar.d).d = gjdVar2;
        gjdVar2.c = valueOf2;
        gjdVar2.b = "index";
        gq9 gq9Var2 = new gq9(b, z);
        gjdVar2.d = gq9Var2;
        dvdVar.d = gq9Var2;
        gq9Var2.c = this.d;
        gq9Var2.b = "mid";
        return dvdVar.toString();
    }
}
