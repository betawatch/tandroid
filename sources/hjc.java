// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hjc extends kr5 {
    public final String b;
    public final String c;

    public hjc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hjc.class != obj.getClass()) {
            return false;
        }
        hjc hjcVar = (hjc) obj;
        return this.a.equals(hjcVar.a) && Objects.equals(this.b, hjcVar.b) && this.c.equals(hjcVar.c);
    }

    public final int hashCode() {
        int i = lu2.i(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // kr5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
