// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class she {
    public final mlf a;
    public final Boolean b;
    public final xpf c;

    public /* synthetic */ she(g5e g5eVar) {
        this.a = (mlf) g5eVar.b;
        this.b = (Boolean) g5eVar.c;
        this.c = (xpf) g5eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof she)) {
            return false;
        }
        she sheVar = (she) obj;
        return tjf.a(this.a, sheVar.a) && tjf.a(this.b, sheVar.b) && tjf.a(null, null) && tjf.a(this.c, sheVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
