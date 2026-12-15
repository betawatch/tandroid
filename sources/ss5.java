// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ss5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ss5(float f, int i, String str, String str2) {
        int i2 = wre.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ss5)) {
            return false;
        }
        ss5 ss5Var = (ss5) obj;
        return j6f.a(this.a, ss5Var.a) && Float.compare(this.b, ss5Var.b) == 0 && this.c == ss5Var.c && j6f.a(this.d, ss5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        byd bydVar = new byd(ss5.class.getSimpleName(), (byte) 2);
        byte b = 29;
        cn9 cn9Var = new cn9(b);
        ((cn9) bydVar.d).d = cn9Var;
        bydVar.d = cn9Var;
        cn9Var.c = this.a;
        cn9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        ard ardVar = new ard(b);
        ((cn9) bydVar.d).d = ardVar;
        bydVar.d = ardVar;
        ardVar.c = valueOf;
        ardVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        ard ardVar2 = new ard(b);
        ((cn9) bydVar.d).d = ardVar2;
        ardVar2.c = valueOf2;
        ardVar2.b = "index";
        cn9 cn9Var2 = new cn9(b);
        ardVar2.d = cn9Var2;
        bydVar.d = cn9Var2;
        cn9Var2.c = this.d;
        cn9Var2.b = "mid";
        return bydVar.toString();
    }
}
