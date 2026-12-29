// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hyg {
    public final hbi a;
    public final Boolean b;
    public final iii c;

    public /* synthetic */ hyg(sbg sbgVar) {
        this.a = (hbi) sbgVar.b;
        this.b = (Boolean) sbgVar.c;
        this.c = (iii) sbgVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hyg)) {
            return false;
        }
        hyg hygVar = (hyg) obj;
        return kxh.a(this.a, hygVar.a) && kxh.a(this.b, hygVar.b) && kxh.a(null, null) && kxh.a(this.c, hygVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
