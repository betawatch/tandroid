// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b09 extends eva {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b09(ProfileActivity profileActivity, Context context, cyb cybVar) {
        super(context, cybVar);
        this.Q0 = profileActivity;
    }

    @Override // eva, qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        super.u(i, f, f2, rb4Var);
        RectF rectF = ProfileActivity.s7;
        this.Q0.d4();
    }
}
