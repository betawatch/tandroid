// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ji6 extends kra {
    public final /* synthetic */ qi6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji6(qi6 qi6Var, Context context, cra craVar, qi6 qi6Var2, ii6 ii6Var, iwb iwbVar) {
        super(context, 0L, craVar, 0, null, null, null, 8, 0, qi6Var2, ii6Var, 0, iwbVar, null);
        this.C2 = qi6Var;
    }

    @Override // kra
    public final boolean I() {
        return true;
    }

    @Override // kra
    public final int M0() {
        return 32;
    }

    @Override // kra
    public final int d1() {
        return 3;
    }

    @Override // kra
    public final TL_stories.MediaArea getStoriesArea() {
        return this.C2.T0;
    }
}
