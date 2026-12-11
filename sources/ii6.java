// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ii6 extends era {
    public final /* synthetic */ pi6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii6(pi6 pi6Var, Context context, wqa wqaVar, pi6 pi6Var2, hi6 hi6Var, ewb ewbVar) {
        super(context, 0L, wqaVar, 0, null, null, null, 8, 0, pi6Var2, hi6Var, 0, ewbVar, null);
        this.C2 = pi6Var;
    }

    @Override // era
    public final boolean I() {
        return true;
    }

    @Override // era
    public final int M0() {
        return 32;
    }

    @Override // era
    public final int d1() {
        return 3;
    }

    @Override // era
    public final TL_stories.MediaArea getStoriesArea() {
        return this.C2.T0;
    }
}
