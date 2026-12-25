// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sy5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public sy5(float f, int i, String str, String str2) {
        int i2 = j3f.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sy5)) {
            return false;
        }
        sy5 sy5Var = (sy5) obj;
        return lif.a(this.a, sy5Var.a) && Float.compare(this.b, sy5Var.b) == 0 && this.c == sy5Var.c && lif.a(this.d, sy5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        x3e x3eVar = new x3e(sy5.class.getSimpleName(), (byte) 6);
        x3e x3eVar2 = new x3e((byte) 3);
        ((x3e) x3eVar.d).d = x3eVar2;
        x3eVar.d = x3eVar2;
        x3eVar2.c = this.a;
        x3eVar2.b = "text";
        String valueOf = String.valueOf(this.b);
        p2e p2eVar = new p2e((byte) 3);
        ((x3e) x3eVar.d).d = p2eVar;
        x3eVar.d = p2eVar;
        p2eVar.c = valueOf;
        p2eVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        p2e p2eVar2 = new p2e((byte) 3);
        ((x3e) x3eVar.d).d = p2eVar2;
        p2eVar2.c = valueOf2;
        p2eVar2.b = "index";
        x3e x3eVar3 = new x3e((byte) 3);
        p2eVar2.d = x3eVar3;
        x3eVar.d = x3eVar3;
        x3eVar3.c = this.d;
        x3eVar3.b = "mid";
        return x3eVar.toString();
    }
}
