// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mx8 extends nsa {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx8(ProfileActivity profileActivity, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.Q0 = profileActivity;
    }

    @Override // nsa, sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        super.A(i, f, f2, ta4Var);
        RectF rectF = ProfileActivity.a7;
        this.Q0.S3();
    }
}
