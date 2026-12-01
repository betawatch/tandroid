// default package

import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qy implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public ry c;

    public final Object clone() {
        try {
            return (qy) super.clone();
        } catch (CloneNotSupportedException e) {
            qmb.h(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qy.class == obj.getClass()) {
            qy qyVar = (qy) obj;
            String str = this.a;
            String str2 = qyVar.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = qyVar.b;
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
        ry ryVar = this.c;
        String str3 = this.a;
        int h = ryVar.h(str3);
        String str4 = "";
        if (h != -1 && (str = ryVar.c[h]) != null) {
            str4 = str;
        }
        int h2 = ryVar.h(str3);
        if (h2 != -1) {
            ryVar.c[h2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
