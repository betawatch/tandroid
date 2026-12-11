// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class px6 {
    public final boolean a;
    public final String b;
    public final String c;

    public px6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || px6.class != obj.getClass()) {
            return false;
        }
        px6 px6Var = (px6) obj;
        return this.a == px6Var.a && Objects.equals(this.b, px6Var.b) && Objects.equals(this.c, px6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
