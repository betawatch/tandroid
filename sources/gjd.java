// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gjd implements xo {
    public static final gjd c;
    public final boolean a;
    public final String b;

    static {
        bza bzaVar = new bza((byte) 13, false);
        bzaVar.b = Boolean.FALSE;
        c = new gjd(bzaVar);
    }

    public gjd(bza bzaVar) {
        this.a = ((Boolean) bzaVar.b).booleanValue();
        this.b = (String) bzaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gjd)) {
            return false;
        }
        gjd gjdVar = (gjd) obj;
        return x5f.a(null, null) && this.a == gjdVar.a && x5f.a(this.b, gjdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
