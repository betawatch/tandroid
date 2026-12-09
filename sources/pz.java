// default package

import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pz implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public qz c;

    public final Object clone() {
        try {
            return (pz) super.clone();
        } catch (CloneNotSupportedException e) {
            bqb.f(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pz.class == obj.getClass()) {
            pz pzVar = (pz) obj;
            String str = this.a;
            String str2 = pzVar.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = pzVar.b;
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
        qz qzVar = this.c;
        String str3 = this.a;
        int h = qzVar.h(str3);
        String str4 = "";
        if (h != -1 && (str = qzVar.c[h]) != null) {
            str4 = str;
        }
        int h2 = qzVar.h(str3);
        if (h2 != -1) {
            qzVar.c[h2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
