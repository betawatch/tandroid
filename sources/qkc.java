// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qkc extends es5 {
    public final String b;
    public final String c;

    public qkc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qkc.class != obj.getClass()) {
            return false;
        }
        qkc qkcVar = (qkc) obj;
        return this.a.equals(qkcVar.a) && Objects.equals(this.b, qkcVar.b) && this.c.equals(qkcVar.c);
    }

    public final int hashCode() {
        int h = zu2.h(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((h + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // es5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
