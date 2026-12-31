// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aw6 {
    public final boolean a;
    public final String b;
    public final String c;

    public aw6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aw6.class != obj.getClass()) {
            return false;
        }
        aw6 aw6Var = (aw6) obj;
        return this.a == aw6Var.a && Objects.equals(this.b, aw6Var.b) && Objects.equals(this.c, aw6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
