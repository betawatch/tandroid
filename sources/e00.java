// default package

import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e00 implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public f00 c;

    public final Object clone() {
        try {
            return (e00) super.clone();
        } catch (CloneNotSupportedException e) {
            wte.l(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e00.class == obj.getClass()) {
            e00 e00Var = (e00) obj;
            String str = this.a;
            String str2 = e00Var.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = e00Var.b;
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
        f00 f00Var = this.c;
        String str3 = this.a;
        int c = f00Var.c(str3);
        String str4 = "";
        if (c != -1 && (str = f00Var.c[c]) != null) {
            str4 = str;
        }
        int c2 = f00Var.c(str3);
        if (c2 != -1) {
            f00Var.c[c2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
