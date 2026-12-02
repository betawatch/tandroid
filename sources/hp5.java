// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hp5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public hp5(float f, int i, String str, String str2) {
        int i2 = nme.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hp5)) {
            return false;
        }
        hp5 hp5Var = (hp5) obj;
        return s0f.a(this.a, hp5Var.a) && Float.compare(this.b, hp5Var.b) == 0 && this.c == hp5Var.c && s0f.a(this.d, hp5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        boolean z = false;
        nxd nxdVar = new nxd(hp5.class.getSimpleName(), (byte) 0);
        byte b = 27;
        is9 is9Var = new is9(b, z);
        ((is9) nxdVar.d).d = is9Var;
        nxdVar.d = is9Var;
        is9Var.c = this.a;
        is9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        qld qldVar = new qld(b, z);
        ((is9) nxdVar.d).d = qldVar;
        nxdVar.d = qldVar;
        qldVar.c = valueOf;
        qldVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        qld qldVar2 = new qld(b, z);
        ((is9) nxdVar.d).d = qldVar2;
        qldVar2.c = valueOf2;
        qldVar2.b = "index";
        is9 is9Var2 = new is9(b, z);
        qldVar2.d = is9Var2;
        nxdVar.d = is9Var2;
        is9Var2.c = this.d;
        is9Var2.b = "mid";
        return nxdVar.toString();
    }
}
