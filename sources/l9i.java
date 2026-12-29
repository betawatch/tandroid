// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l9i {
    public final i9i a;
    public final Integer b;

    public /* synthetic */ l9i(ul9 ul9Var) {
        this.a = (i9i) ul9Var.b;
        this.b = (Integer) ul9Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l9i)) {
            return false;
        }
        l9i l9iVar = (l9i) obj;
        return kxh.a(this.a, l9iVar.a) && kxh.a(this.b, l9iVar.b) && kxh.a(null, null) && kxh.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
