// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class avg {
    public final syh a;
    public final Boolean b;
    public final f3i c;

    public /* synthetic */ avg(sbg sbgVar) {
        this.a = (syh) sbgVar.b;
        this.b = (Boolean) sbgVar.c;
        this.c = (f3i) sbgVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof avg)) {
            return false;
        }
        avg avgVar = (avg) obj;
        return kxh.a(this.a, avgVar.a) && kxh.a(this.b, avgVar.b) && kxh.a(null, null) && kxh.a(this.c, avgVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
