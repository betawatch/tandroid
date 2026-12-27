// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ly5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ly5(float f, int i, String str, String str2) {
        int i2 = jmg.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ly5)) {
            return false;
        }
        ly5 ly5Var = (ly5) obj;
        return m1h.a(this.a, ly5Var.a) && Float.compare(this.b, ly5Var.b) == 0 && this.c == ly5Var.c && m1h.a(this.d, ly5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        ymf ymfVar = new ymf(ly5.class.getSimpleName(), (byte) 6);
        ymf ymfVar2 = new ymf((byte) 3);
        ((ymf) ymfVar.d).d = ymfVar2;
        ymfVar.d = ymfVar2;
        ymfVar2.c = this.a;
        ymfVar2.b = "text";
        String valueOf = String.valueOf(this.b);
        qlf qlfVar = new qlf((byte) 3);
        ((ymf) ymfVar.d).d = qlfVar;
        ymfVar.d = qlfVar;
        qlfVar.c = valueOf;
        qlfVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        qlf qlfVar2 = new qlf((byte) 3);
        ((ymf) ymfVar.d).d = qlfVar2;
        qlfVar2.c = valueOf2;
        qlfVar2.b = "index";
        ymf ymfVar3 = new ymf((byte) 3);
        qlfVar2.d = ymfVar3;
        ymfVar.d = ymfVar3;
        ymfVar3.c = this.d;
        ymfVar3.b = "mid";
        return ymfVar.toString();
    }
}
