// default package

import j$.util.Objects;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gq0 extends la {
    public final String c;
    public final TL_stories.Boost d;
    public gkc e;
    public boolean f;
    public final int g;

    public gq0(TL_stories.Boost boost, boolean z, int i) {
        super(5, true);
        this.d = boost;
        this.f = z;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        gkc gkcVar;
        boolean z = this.f;
        if (this == obj) {
            return true;
        }
        if (obj == null || gq0.class != obj.getClass()) {
            return false;
        }
        gq0 gq0Var = (gq0) obj;
        TL_stories.Boost boost = gq0Var.d;
        boolean z2 = gq0Var.f;
        gkc gkcVar2 = this.e;
        if (gkcVar2 != null && (gkcVar = gq0Var.e) != null) {
            return gkcVar2.id == gkcVar.id && z == z2;
        }
        TL_stories.Boost boost2 = this.d;
        if (boost2 == null || boost == null) {
            return true;
        }
        return boost2.id.hashCode() == boost.id.hashCode() && z == z2 && this.g == gq0Var.g;
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.d, this.e, Boolean.valueOf(this.f), Integer.valueOf(this.g));
    }

    public gq0(int i, String str) {
        super(i, false);
        this.c = str;
    }
}
