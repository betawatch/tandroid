// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class og6 extends uoa {
    public final /* synthetic */ vg6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og6(vg6 vg6Var, Context context, moa moaVar, vg6 vg6Var2, ng6 ng6Var, stb stbVar) {
        super(context, 0L, moaVar, 0, null, null, null, 8, 0, vg6Var2, ng6Var, 0, stbVar, null);
        this.x2 = vg6Var;
    }

    @Override // uoa
    public final boolean H() {
        return true;
    }

    @Override // uoa
    public final int I0() {
        return 32;
    }

    @Override // uoa
    public final int Z0() {
        return 3;
    }

    @Override // uoa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.x2.T0;
    }
}
