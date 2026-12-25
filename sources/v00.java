// default package

import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v00 implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public w00 c;

    public final Object clone() {
        try {
            return (v00) super.clone();
        } catch (CloneNotSupportedException e) {
            qac.k(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v00.class == obj.getClass()) {
            v00 v00Var = (v00) obj;
            String str = this.a;
            String str2 = v00Var.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = v00Var.b;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        String str = this.a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        String str;
        String str2 = (String) obj;
        w00 w00Var = this.c;
        String str3 = this.a;
        int c = w00Var.c(str3);
        String str4 = "";
        if (c != -1 && (str = w00Var.c[c]) != null) {
            str4 = str;
        }
        int c2 = w00Var.c(str3);
        if (c2 != -1) {
            w00Var.c[c2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
