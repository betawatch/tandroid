// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ov8 extends kqa {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov8(ProfileActivity profileActivity, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.Q0 = profileActivity;
    }

    @Override // kqa, z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        super.v(i, f, f2, aa4Var);
        RectF rectF = ProfileActivity.Z6;
        this.Q0.R3();
    }
}
