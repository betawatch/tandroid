// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a57 {
    public final boolean a;
    public final String b;
    public final String c;

    public a57(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a57.class != obj.getClass()) {
            return false;
        }
        a57 a57Var = (a57) obj;
        return this.a == a57Var.a && Objects.equals(this.b, a57Var.b) && Objects.equals(this.c, a57Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
