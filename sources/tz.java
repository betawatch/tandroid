// default package

import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tz implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public uz c;

    public final Object clone() {
        try {
            return (tz) super.clone();
        } catch (CloneNotSupportedException e) {
            nhc.n(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tz.class == obj.getClass()) {
            tz tzVar = (tz) obj;
            String str = this.a;
            String str2 = tzVar.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = tzVar.b;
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
        uz uzVar = this.c;
        String str3 = this.a;
        int f = uzVar.f(str3);
        String str4 = "";
        if (f != -1 && (str = uzVar.c[f]) != null) {
            str4 = str;
        }
        int f2 = uzVar.f(str3);
        if (f2 != -1) {
            uzVar.c[f2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
