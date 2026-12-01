// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uf6 extends eoa {
    public final /* synthetic */ bg6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf6(bg6 bg6Var, Context context, wna wnaVar, bg6 bg6Var2, tf6 tf6Var, ysb ysbVar) {
        super(context, 0L, wnaVar, 0, null, null, null, 8, 0, bg6Var2, tf6Var, 0, ysbVar, null);
        this.x2 = bg6Var;
    }

    @Override // eoa
    public final boolean H() {
        return true;
    }

    @Override // eoa
    public final int I0() {
        return 32;
    }

    @Override // eoa
    public final int Z0() {
        return 3;
    }

    @Override // eoa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.x2.T0;
    }
}
