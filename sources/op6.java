// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class op6 extends t0b {
    public final /* synthetic */ vp6 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op6(vp6 vp6Var, Context context, l0b l0bVar, vp6 vp6Var2, np6 np6Var, bqd bqdVar) {
        super(context, 0L, l0bVar, 0, null, null, null, 8, 0, vp6Var2, np6Var, 0, bqdVar, null);
        this.n2 = vp6Var;
    }

    @Override // t0b
    public final boolean I() {
        return true;
    }

    @Override // t0b
    public final int O0() {
        return 32;
    }

    @Override // t0b
    public final int f1() {
        return 3;
    }

    @Override // t0b
    public final TL_stories.MediaArea getStoriesArea() {
        return this.n2.W0;
    }
}
