// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ew8 extends ara {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew8(ProfileActivity profileActivity, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.Q0 = profileActivity;
    }

    @Override // ara, sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        super.D(i, f, f2, ta4Var);
        RectF rectF = ProfileActivity.Z6;
        this.Q0.S3();
    }
}
