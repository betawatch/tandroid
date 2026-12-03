// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class py9 extends ka {
    public final ry9 c;
    public final String d;

    public py9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        ry9 ry9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || py9.class != obj.getClass()) {
            return false;
        }
        py9 py9Var = (py9) obj;
        if (this.a != py9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, py9Var.d);
        }
        ry9 ry9Var2 = this.c;
        return ry9Var2 == null || (ry9Var = py9Var.c) == null || ry9Var2.d == ry9Var.d;
    }

    public py9(ry9 ry9Var) {
        super(2, false);
        this.c = ry9Var;
    }

    public py9(int i) {
        super(i, false);
        this.c = null;
    }
}
