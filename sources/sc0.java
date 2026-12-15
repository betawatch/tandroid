// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sc0 {
    public int a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;

    public final sc0 a() {
        sc0 sc0Var = new sc0();
        sc0Var.c = this.c;
        sc0Var.d = this.d;
        sc0Var.e = this.e;
        sc0Var.f = this.f;
        sc0Var.b = this.b;
        return sc0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc0)) {
            return false;
        }
        sc0 sc0Var = (sc0) obj;
        return this.c == sc0Var.c && this.d == sc0Var.d && this.e == sc0Var.e && this.f == sc0Var.f;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f));
    }
}
