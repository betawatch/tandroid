// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oo6 extends m0b {
    public final /* synthetic */ vo6 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo6(vo6 vo6Var, Context context, e0b e0bVar, vo6 vo6Var2, no6 no6Var, f6c f6cVar) {
        super(context, 0L, e0bVar, 0, null, null, null, 8, 0, vo6Var2, no6Var, 0, f6cVar, null);
        this.m2 = vo6Var;
    }

    @Override // m0b
    public final boolean H() {
        return true;
    }

    @Override // m0b
    public final int N0() {
        return 32;
    }

    @Override // m0b
    public final int e1() {
        return 3;
    }

    @Override // m0b
    public final TL_stories.MediaArea getStoriesArea() {
        return this.m2.W0;
    }
}
