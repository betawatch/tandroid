// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class us5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public us5(float f, int i, String str, String str2) {
        int i2 = yre.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof us5)) {
            return false;
        }
        us5 us5Var = (us5) obj;
        return l6f.a(this.a, us5Var.a) && Float.compare(this.b, us5Var.b) == 0 && this.c == us5Var.c && l6f.a(this.d, us5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        dyd dydVar = new dyd(us5.class.getSimpleName(), (byte) 2);
        byte b = 29;
        en9 en9Var = new en9(b);
        ((en9) dydVar.d).d = en9Var;
        dydVar.d = en9Var;
        en9Var.c = this.a;
        en9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        crd crdVar = new crd(b);
        ((en9) dydVar.d).d = crdVar;
        dydVar.d = crdVar;
        crdVar.c = valueOf;
        crdVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        crd crdVar2 = new crd(b);
        ((en9) dydVar.d).d = crdVar2;
        crdVar2.c = valueOf2;
        crdVar2.b = "index";
        en9 en9Var2 = new en9(b);
        crdVar2.d = en9Var2;
        dydVar.d = en9Var2;
        en9Var2.c = this.d;
        en9Var2.b = "mid";
        return dydVar.toString();
    }
}
