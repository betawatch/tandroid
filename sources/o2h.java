// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o2h {
    public final g6i a;
    public final Boolean b;
    public final sai c;

    public /* synthetic */ o2h(qqf qqfVar) {
        this.a = (g6i) qqfVar.b;
        this.b = (Boolean) qqfVar.c;
        this.c = (sai) qqfVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o2h)) {
            return false;
        }
        o2h o2hVar = (o2h) obj;
        return t5i.a(this.a, o2hVar.a) && t5i.a(this.b, o2hVar.b) && t5i.a(null, null) && t5i.a(this.c, o2hVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
