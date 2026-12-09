// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jqf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ jqf(ao2 ao2Var) {
        this.a = (Boolean) ao2Var.b;
        this.b = (Boolean) ao2Var.c;
        this.c = (Boolean) ao2Var.d;
        this.d = (Boolean) ao2Var.e;
        this.e = (Boolean) ao2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jqf)) {
            return false;
        }
        jqf jqfVar = (jqf) obj;
        return m4f.a(this.a, jqfVar.a) && m4f.a(this.b, jqfVar.b) && m4f.a(this.c, jqfVar.c) && m4f.a(this.d, jqfVar.d) && m4f.a(this.e, jqfVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
