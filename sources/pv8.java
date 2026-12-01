// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pv8 extends lqa {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv8(ProfileActivity profileActivity, Context context, atb atbVar) {
        super(context, atbVar);
        this.Q0 = profileActivity;
    }

    @Override // lqa, y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        super.v(i, f, f2, z94Var);
        RectF rectF = ProfileActivity.Z6;
        this.Q0.S3();
    }
}
