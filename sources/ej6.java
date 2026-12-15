// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ej6 extends nsa {
    public final /* synthetic */ lj6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej6(lj6 lj6Var, Context context, fsa fsaVar, lj6 lj6Var2, dj6 dj6Var, rxb rxbVar) {
        super(context, 0L, fsaVar, 0, null, null, null, 8, 0, lj6Var2, dj6Var, 0, rxbVar, null);
        this.C2 = lj6Var;
    }

    @Override // nsa
    public final boolean I() {
        return true;
    }

    @Override // nsa
    public final int M0() {
        return 32;
    }

    @Override // nsa
    public final int d1() {
        return 3;
    }

    @Override // nsa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.C2.T0;
    }
}
