// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pg6 extends uoa {
    public final /* synthetic */ wg6 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg6(wg6 wg6Var, Context context, moa moaVar, wg6 wg6Var2, og6 og6Var, stb stbVar) {
        super(context, 0L, moaVar, 0, null, null, null, 8, 0, wg6Var2, og6Var, 0, stbVar, null);
        this.z2 = wg6Var;
    }

    @Override // uoa
    public final boolean I() {
        return true;
    }

    @Override // uoa
    public final int M0() {
        return 32;
    }

    @Override // uoa
    public final int d1() {
        return 3;
    }

    @Override // uoa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.z2.T0;
    }
}
