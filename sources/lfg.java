// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lfg {
    public final vp a;
    public final a94 b;

    public /* synthetic */ lfg(vp vpVar, a94 a94Var) {
        this.a = vpVar;
        this.b = a94Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lfg)) {
            return false;
        }
        lfg lfgVar = (lfg) obj;
        return y5i.a(this.a, lfgVar.a) && y5i.a(this.b, lfgVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        nf3 nf3Var = new nf3(this);
        nf3Var.b(this.a, "key");
        nf3Var.b(this.b, "feature");
        return nf3Var.toString();
    }
}
