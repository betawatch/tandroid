// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pp2 extends gs5 {
    public final String b;
    public final String c;
    public final String d;

    public pp2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pp2.class != obj.getClass()) {
            return false;
        }
        pp2 pp2Var = (pp2) obj;
        return this.c.equals(pp2Var.c) && this.b.equals(pp2Var.b) && Objects.equals(this.d, pp2Var.d);
    }

    public final int hashCode() {
        int h = zu2.h(zu2.h(527, 31, this.b), 31, this.c);
        String str = this.d;
        return h + (str != null ? str.hashCode() : 0);
    }

    @Override // gs5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
