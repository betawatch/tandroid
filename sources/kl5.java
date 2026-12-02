// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kl5 {
    public final dr4 a;
    public final String b;
    public final String c;

    public kl5(dr4 dr4Var, String str, String str2) {
        cr4 a = dr4Var.a();
        a.a = null;
        a.l = null;
        this.a = new dr4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl5)) {
            return false;
        }
        kl5 kl5Var = (kl5) obj;
        return this.a.equals(kl5Var.a) && Objects.equals(this.b, kl5Var.b) && Objects.equals(this.c, kl5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
