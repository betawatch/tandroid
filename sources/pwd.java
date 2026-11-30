// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pwd {
    public final m0f a;
    public final Boolean b;
    public final y4f c;

    public /* synthetic */ pwd(ewd ewdVar) {
        this.a = (m0f) ewdVar.b;
        this.b = (Boolean) ewdVar.c;
        this.c = (y4f) ewdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pwd)) {
            return false;
        }
        pwd pwdVar = (pwd) obj;
        return txe.a(this.a, pwdVar.a) && txe.a(this.b, pwdVar.b) && txe.a(null, null) && txe.a(this.c, pwdVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
