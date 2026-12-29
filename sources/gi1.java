// default package

import j$.util.Objects;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gi1 extends la {
    public final String c;
    public final TL_stories.Boost d;
    public ymc e;
    public boolean f;
    public final int g;

    public gi1(TL_stories.Boost boost, boolean z, int i) {
        super(5, true);
        this.d = boost;
        this.f = z;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        ymc ymcVar;
        boolean z = this.f;
        if (this == obj) {
            return true;
        }
        if (obj == null || gi1.class != obj.getClass()) {
            return false;
        }
        gi1 gi1Var = (gi1) obj;
        TL_stories.Boost boost = gi1Var.d;
        boolean z2 = gi1Var.f;
        ymc ymcVar2 = this.e;
        if (ymcVar2 != null && (ymcVar = gi1Var.e) != null) {
            return ymcVar2.id == ymcVar.id && z == z2;
        }
        TL_stories.Boost boost2 = this.d;
        if (boost2 == null || boost == null) {
            return true;
        }
        return boost2.id.hashCode() == boost.id.hashCode() && z == z2 && this.g == gi1Var.g;
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.d, this.e, Boolean.valueOf(this.f), Integer.valueOf(this.g));
    }

    public gi1(int i, String str) {
        super(i, false);
        this.c = str;
    }
}
