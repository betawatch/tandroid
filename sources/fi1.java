// default package

import j$.util.Objects;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fi1 extends la {
    public final String c;
    public final TL_stories.Boost d;
    public gkc e;
    public boolean f;
    public final int g;

    public fi1(TL_stories.Boost boost, boolean z, int i) {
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
        if (obj == null || fi1.class != obj.getClass()) {
            return false;
        }
        fi1 fi1Var = (fi1) obj;
        TL_stories.Boost boost = fi1Var.d;
        boolean z2 = fi1Var.f;
        gkc gkcVar2 = this.e;
        if (gkcVar2 != null && (gkcVar = fi1Var.e) != null) {
            return gkcVar2.id == gkcVar.id && z == z2;
        }
        TL_stories.Boost boost2 = this.d;
        if (boost2 == null || boost == null) {
            return true;
        }
        return boost2.id.hashCode() == boost.id.hashCode() && z == z2 && this.g == fi1Var.g;
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.d, this.e, Boolean.valueOf(this.f), Integer.valueOf(this.g));
    }

    public fi1(int i, String str) {
        super(i, false);
        this.c = str;
    }
}
