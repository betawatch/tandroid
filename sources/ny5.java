// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ny5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ny5(float f, int i, String str, String str2) {
        int i2 = yng.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ny5)) {
            return false;
        }
        ny5 ny5Var = (ny5) obj;
        return a3h.a(this.a, ny5Var.a) && Float.compare(this.b, ny5Var.b) == 0 && this.c == ny5Var.c && a3h.a(this.d, ny5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        nof nofVar = new nof(ny5.class.getSimpleName(), (byte) 6);
        nof nofVar2 = new nof((byte) 3);
        ((nof) nofVar.d).d = nofVar2;
        nofVar.d = nofVar2;
        nofVar2.c = this.a;
        nofVar2.b = "text";
        String valueOf = String.valueOf(this.b);
        fnf fnfVar = new fnf((byte) 3);
        ((nof) nofVar.d).d = fnfVar;
        nofVar.d = fnfVar;
        fnfVar.c = valueOf;
        fnfVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        fnf fnfVar2 = new fnf((byte) 3);
        ((nof) nofVar.d).d = fnfVar2;
        fnfVar2.c = valueOf2;
        fnfVar2.b = "index";
        nof nofVar3 = new nof((byte) 3);
        fnfVar2.d = nofVar3;
        nofVar.d = nofVar3;
        nofVar3.c = this.d;
        nofVar3.b = "mid";
        return nofVar.toString();
    }
}
