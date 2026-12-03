// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rv8 extends ny8 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv8(ProfileActivity profileActivity, Context context, long j, a aVar, hv8 hv8Var, qv8 qv8Var, jy8 jy8Var, fy8 fy8Var) {
        super(context, j, aVar, hv8Var, qv8Var, jy8Var, fy8Var);
        this.t1 = profileActivity;
    }

    @Override // ny8
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.I1();
    }
}
