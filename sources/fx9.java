// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fx9 extends na {
    public final hx9 c;
    public final String d;

    public fx9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        hx9 hx9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || fx9.class != obj.getClass()) {
            return false;
        }
        fx9 fx9Var = (fx9) obj;
        if (this.a != fx9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, fx9Var.d);
        }
        hx9 hx9Var2 = this.c;
        return hx9Var2 == null || (hx9Var = fx9Var.c) == null || hx9Var2.d == hx9Var.d;
    }

    public fx9(hx9 hx9Var) {
        super(2, false);
        this.c = hx9Var;
    }

    public fx9(int i) {
        super(i, false);
        this.c = null;
    }
}
