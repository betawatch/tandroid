// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tp5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public tp5(float f, int i, String str, String str2) {
        int i2 = nph.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tp5)) {
            return false;
        }
        tp5 tp5Var = (tp5) obj;
        return t5i.a(this.a, tp5Var.a) && Float.compare(this.b, tp5Var.b) == 0 && this.c == tp5Var.c && t5i.a(this.d, tp5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        qqf qqfVar = new qqf(tp5.class.getSimpleName(), (byte) 16);
        byte b = 13;
        qqf qqfVar2 = new qqf(b);
        ((qqf) qqfVar.d).d = qqfVar2;
        qqfVar.d = qqfVar2;
        qqfVar2.c = this.a;
        qqfVar2.b = "text";
        String valueOf = String.valueOf(this.b);
        wog wogVar = new wog(b);
        ((qqf) qqfVar.d).d = wogVar;
        qqfVar.d = wogVar;
        wogVar.c = valueOf;
        wogVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        wog wogVar2 = new wog(b);
        ((qqf) qqfVar.d).d = wogVar2;
        wogVar2.c = valueOf2;
        wogVar2.b = "index";
        qqf qqfVar3 = new qqf(b);
        wogVar2.d = qqfVar3;
        qqfVar.d = qqfVar3;
        qqfVar3.c = this.d;
        qqfVar3.b = "mid";
        return qqfVar.toString();
    }
}
