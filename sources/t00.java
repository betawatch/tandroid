// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t00 implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public u00 c;

    public final Object clone() {
        try {
            return (t00) super.clone();
        } catch (CloneNotSupportedException e) {
            mvd.j(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t00.class == obj.getClass()) {
            t00 t00Var = (t00) obj;
            String str = this.a;
            String str2 = t00Var.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = t00Var.b;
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
        u00 u00Var = this.c;
        String str3 = this.a;
        int c = u00Var.c(str3);
        String str4 = "";
        if (c != -1 && (str = u00Var.c[c]) != null) {
            str4 = str;
        }
        int c2 = u00Var.c(str3);
        if (c2 != -1) {
            u00Var.c[c2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
