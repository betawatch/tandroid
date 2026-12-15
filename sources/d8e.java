// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d8e {
    public final glf a;
    public final Boolean b;
    public final isf c;

    public /* synthetic */ d8e(dyd dydVar) {
        this.a = (glf) dydVar.b;
        this.b = (Boolean) dydVar.c;
        this.c = (isf) dydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d8e)) {
            return false;
        }
        d8e d8eVar = (d8e) obj;
        return l6f.a(this.a, d8eVar.a) && l6f.a(this.b, d8eVar.b) && l6f.a(null, null) && l6f.a(this.c, d8eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
