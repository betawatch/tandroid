// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rd6 extends sla {
    public final /* synthetic */ yd6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd6(yd6 yd6Var, Context context, kla klaVar, yd6 yd6Var2, qd6 qd6Var, kqb kqbVar) {
        super(context, 0L, klaVar, 0, null, null, null, 8, 0, yd6Var2, qd6Var, 0, kqbVar, null);
        this.x2 = yd6Var;
    }

    @Override // sla
    public final boolean H() {
        return true;
    }

    @Override // sla
    public final int I0() {
        return 32;
    }

    @Override // sla
    public final int Z0() {
        return 3;
    }

    @Override // sla
    public final TL_stories.MediaArea getStoriesArea() {
        return this.x2.T0;
    }
}
