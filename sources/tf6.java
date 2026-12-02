// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tf6 extends foa {
    public final /* synthetic */ ag6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf6(ag6 ag6Var, Context context, xna xnaVar, ag6 ag6Var2, sf6 sf6Var, atb atbVar) {
        super(context, 0L, xnaVar, 0, null, null, null, 8, 0, ag6Var2, sf6Var, 0, atbVar, null);
        this.x2 = ag6Var;
    }

    @Override // foa
    public final boolean H() {
        return true;
    }

    @Override // foa
    public final int I0() {
        return 32;
    }

    @Override // foa
    public final int Z0() {
        return 3;
    }

    @Override // foa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.x2.T0;
    }
}
