// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fw6 {
    public final boolean a;
    public final String b;
    public final String c;

    public fw6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fw6.class != obj.getClass()) {
            return false;
        }
        fw6 fw6Var = (fw6) obj;
        return this.a == fw6Var.a && Objects.equals(this.b, fw6Var.b) && Objects.equals(this.c, fw6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
