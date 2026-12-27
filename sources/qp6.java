// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qp6 extends s1b {
    public final /* synthetic */ xp6 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp6(xp6 xp6Var, Context context, k1b k1bVar, xp6 xp6Var2, pp6 pp6Var, krd krdVar) {
        super(context, 0L, k1bVar, 0, null, null, null, 8, 0, xp6Var2, pp6Var, 0, krdVar, null);
        this.n2 = xp6Var;
    }

    @Override // s1b
    public final boolean I() {
        return true;
    }

    @Override // s1b
    public final int O0() {
        return 32;
    }

    @Override // s1b
    public final int f1() {
        return 3;
    }

    @Override // s1b
    public final TL_stories.MediaArea getStoriesArea() {
        return this.n2.W0;
    }
}
