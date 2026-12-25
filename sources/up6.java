// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class up6 extends a1b {
    public final /* synthetic */ bq6 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up6(bq6 bq6Var, Context context, s0b s0bVar, bq6 bq6Var2, tp6 tp6Var, z6c z6cVar) {
        super(context, 0L, s0bVar, 0, null, null, null, 8, 0, bq6Var2, tp6Var, 0, z6cVar, null);
        this.n2 = bq6Var;
    }

    @Override // a1b
    public final boolean I() {
        return true;
    }

    @Override // a1b
    public final int O0() {
        return 32;
    }

    @Override // a1b
    public final int f1() {
        return 3;
    }

    @Override // a1b
    public final TL_stories.MediaArea getStoriesArea() {
        return this.n2.W0;
    }
}
