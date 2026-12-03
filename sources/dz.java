// default package

import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dz implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public ez c;

    public final Object clone() {
        try {
            return (dz) super.clone();
        } catch (CloneNotSupportedException e) {
            jnb.h(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dz.class == obj.getClass()) {
            dz dzVar = (dz) obj;
            String str = this.a;
            String str2 = dzVar.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = dzVar.b;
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
        ez ezVar = this.c;
        String str3 = this.a;
        int h = ezVar.h(str3);
        String str4 = "";
        if (h != -1 && (str = ezVar.c[h]) != null) {
            str4 = str;
        }
        int h2 = ezVar.h(str3);
        if (h2 != -1) {
            ezVar.c[h2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
