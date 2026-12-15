// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hj6 extends rsa {
    public final /* synthetic */ oj6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj6(oj6 oj6Var, Context context, jsa jsaVar, oj6 oj6Var2, gj6 gj6Var, ayb aybVar) {
        super(context, 0L, jsaVar, 0, null, null, null, 8, 0, oj6Var2, gj6Var, 0, aybVar, null);
        this.C2 = oj6Var;
    }

    @Override // rsa
    public final boolean I() {
        return true;
    }

    @Override // rsa
    public final int M0() {
        return 32;
    }

    @Override // rsa
    public final int d1() {
        return 3;
    }

    @Override // rsa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.C2.T0;
    }
}
