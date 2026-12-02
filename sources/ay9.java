// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ay9 extends ja {
    public final cy9 c;
    public final String d;

    public ay9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        cy9 cy9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || ay9.class != obj.getClass()) {
            return false;
        }
        ay9 ay9Var = (ay9) obj;
        if (this.a != ay9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, ay9Var.d);
        }
        cy9 cy9Var2 = this.c;
        return cy9Var2 == null || (cy9Var = ay9Var.c) == null || cy9Var2.d == cy9Var.d;
    }

    public ay9(cy9 cy9Var) {
        super(2, false);
        this.c = cy9Var;
    }

    public ay9(int i) {
        super(i, false);
        this.c = null;
    }
}
