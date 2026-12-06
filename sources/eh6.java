// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eh6 extends oqa {
    public final /* synthetic */ lh6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh6(lh6 lh6Var, Context context, gqa gqaVar, lh6 lh6Var2, dh6 dh6Var, nvb nvbVar) {
        super(context, 0L, gqaVar, 0, null, null, null, 8, 0, lh6Var2, dh6Var, 0, nvbVar, null);
        this.C2 = lh6Var;
    }

    @Override // oqa
    public final boolean I() {
        return true;
    }

    @Override // oqa
    public final int M0() {
        return 32;
    }

    @Override // oqa
    public final int d1() {
        return 3;
    }

    @Override // oqa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.C2.T0;
    }
}
