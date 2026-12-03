// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qy9 extends ka {
    public final sy9 c;
    public final String d;

    public qy9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        sy9 sy9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || qy9.class != obj.getClass()) {
            return false;
        }
        qy9 qy9Var = (qy9) obj;
        if (this.a != qy9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, qy9Var.d);
        }
        sy9 sy9Var2 = this.c;
        return sy9Var2 == null || (sy9Var = qy9Var.c) == null || sy9Var2.d == sy9Var.d;
    }

    public qy9(sy9 sy9Var) {
        super(2, false);
        this.c = sy9Var;
    }

    public qy9(int i) {
        super(i, false);
        this.c = null;
    }
}
