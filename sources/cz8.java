// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cz8 extends xta {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz8(ProfileActivity profileActivity, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.Q0 = profileActivity;
    }

    @Override // xta, ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        super.t(i, f, f2, bb4Var);
        RectF rectF = ProfileActivity.s7;
        this.Q0.c4();
    }
}
