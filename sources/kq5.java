// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kq5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public kq5(float f, int i, String str, String str2) {
        int i2 = ape.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kq5)) {
            return false;
        }
        kq5 kq5Var = (kq5) obj;
        return k3f.a(this.a, kq5Var.a) && Float.compare(this.b, kq5Var.b) == 0 && this.c == kq5Var.c && k3f.a(this.d, kq5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        boolean z = false;
        c0e c0eVar = new c0e(kq5.class.getSimpleName(), (byte) 0);
        byte b = 27;
        du9 du9Var = new du9(b, z);
        ((du9) c0eVar.d).d = du9Var;
        c0eVar.d = du9Var;
        du9Var.c = this.a;
        du9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        fod fodVar = new fod(b, z);
        ((du9) c0eVar.d).d = fodVar;
        c0eVar.d = fodVar;
        fodVar.c = valueOf;
        fodVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        fod fodVar2 = new fod(b, z);
        ((du9) c0eVar.d).d = fodVar2;
        fodVar2.c = valueOf2;
        fodVar2.b = "index";
        du9 du9Var2 = new du9(b, z);
        fodVar2.d = du9Var2;
        c0eVar.d = du9Var2;
        du9Var2.c = this.d;
        du9Var2.b = "mid";
        return c0eVar.toString();
    }
}
