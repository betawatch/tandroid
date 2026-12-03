// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ng6 extends toa {
    public final /* synthetic */ ug6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng6(ug6 ug6Var, Context context, loa loaVar, ug6 ug6Var2, mg6 mg6Var, rtb rtbVar) {
        super(context, 0L, loaVar, 0, null, null, null, 8, 0, ug6Var2, mg6Var, 0, rtbVar, null);
        this.x2 = ug6Var;
    }

    @Override // toa
    public final boolean H() {
        return true;
    }

    @Override // toa
    public final int I0() {
        return 32;
    }

    @Override // toa
    public final int Z0() {
        return 3;
    }

    @Override // toa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.x2.T0;
    }
}
