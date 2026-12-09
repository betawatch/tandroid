// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rc0 {
    public int a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;

    public final rc0 a() {
        rc0 rc0Var = new rc0();
        rc0Var.c = this.c;
        rc0Var.d = this.d;
        rc0Var.e = this.e;
        rc0Var.f = this.f;
        rc0Var.b = this.b;
        return rc0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc0)) {
            return false;
        }
        rc0 rc0Var = (rc0) obj;
        return this.c == rc0Var.c && this.d == rc0Var.d && this.e == rc0Var.e && this.f == rc0Var.f;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f));
    }
}
