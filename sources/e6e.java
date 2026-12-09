// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e6e {
    public final ijf a;
    public final Boolean b;
    public final jqf c;

    public /* synthetic */ e6e(z0e z0eVar) {
        this.a = (ijf) z0eVar.b;
        this.b = (Boolean) z0eVar.c;
        this.c = (jqf) z0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e6e)) {
            return false;
        }
        e6e e6eVar = (e6e) obj;
        return m4f.a(this.a, e6eVar.a) && m4f.a(this.b, e6eVar.b) && m4f.a(null, null) && m4f.a(this.c, e6eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
