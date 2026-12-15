// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class i56 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = gmc.a;
        c = "0";
        d = "1";
    }

    public i56(String str, String str2) {
        this.a = gmc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i56.class == obj.getClass()) {
            i56 i56Var = (i56) obj;
            if (Objects.equals(this.a, i56Var.a) && Objects.equals(this.b, i56Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        String str = this.a;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ lang=");
        sb.append(this.a);
        sb.append(", '");
        return o40.l(sb, this.b, "' }");
    }
}
