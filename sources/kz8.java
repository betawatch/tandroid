// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kz8 extends mta {
    public final /* synthetic */ ProfileActivity T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz8(ProfileActivity profileActivity, Context context, wie wieVar) {
        super(context, wieVar);
        this.T0 = profileActivity;
    }

    @Override // mta, kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        super.G(i, f, f2, lc4Var);
        RectF rectF = ProfileActivity.o7;
        this.T0.p4();
    }
}
