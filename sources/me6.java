// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class me6 extends zla {
    public final /* synthetic */ te6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me6(te6 te6Var, Context context, rla rlaVar, te6 te6Var2, le6 le6Var, wqb wqbVar) {
        super(context, 0L, rlaVar, 0, null, null, null, 8, 0, te6Var2, le6Var, 0, wqbVar, null);
        this.x2 = te6Var;
    }

    @Override // zla
    public final boolean H() {
        return true;
    }

    @Override // zla
    public final int I0() {
        return 32;
    }

    @Override // zla
    public final int Z0() {
        return 3;
    }

    @Override // zla
    public final TL_stories.MediaArea getStoriesArea() {
        return this.x2.T0;
    }
}
