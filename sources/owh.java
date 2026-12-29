// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class owh {
    public final ewh a;
    public final Integer b;

    public /* synthetic */ owh(uk9 uk9Var) {
        this.a = (ewh) uk9Var.b;
        this.b = (Integer) uk9Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof owh)) {
            return false;
        }
        owh owhVar = (owh) obj;
        return kxh.a(this.a, owhVar.a) && kxh.a(this.b, owhVar.b) && kxh.a(null, null) && kxh.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
