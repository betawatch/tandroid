// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gj6 extends qsa {
    public final /* synthetic */ nj6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj6(nj6 nj6Var, Context context, isa isaVar, nj6 nj6Var2, fj6 fj6Var, yxb yxbVar) {
        super(context, 0L, isaVar, 0, null, null, null, 8, 0, nj6Var2, fj6Var, 0, yxbVar, null);
        this.C2 = nj6Var;
    }

    @Override // qsa
    public final boolean I() {
        return true;
    }

    @Override // qsa
    public final int M0() {
        return 32;
    }

    @Override // qsa
    public final int d1() {
        return 3;
    }

    @Override // qsa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.C2.T0;
    }
}
