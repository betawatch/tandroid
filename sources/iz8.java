// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class iz8 extends k29 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz8(ProfileActivity profileActivity, Context context, long j, a aVar, yy8 yy8Var, hz8 hz8Var, g29 g29Var, b29 b29Var) {
        super(context, j, aVar, yy8Var, hz8Var, g29Var, b29Var);
        this.t1 = profileActivity;
    }

    @Override // k29
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.O1();
    }
}
