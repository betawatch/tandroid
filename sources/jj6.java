// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jj6 extends tsa {
    public final /* synthetic */ qj6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj6(qj6 qj6Var, Context context, lsa lsaVar, qj6 qj6Var2, ij6 ij6Var, cyb cybVar) {
        super(context, 0L, lsaVar, 0, null, null, null, 8, 0, qj6Var2, ij6Var, 0, cybVar, null);
        this.C2 = qj6Var;
    }

    @Override // tsa
    public final boolean I() {
        return true;
    }

    @Override // tsa
    public final int M0() {
        return 32;
    }

    @Override // tsa
    public final int d1() {
        return 3;
    }

    @Override // tsa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.C2.T0;
    }
}
