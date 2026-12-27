// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p69 extends m99 {
    public final /* synthetic */ ProfileActivity w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p69(ProfileActivity profileActivity, Context context, long j, a aVar, d69 d69Var, o69 o69Var, i99 i99Var, e99 e99Var) {
        super(context, j, aVar, d69Var, o69Var, i99Var, e99Var);
        this.w1 = profileActivity;
    }

    @Override // m99
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.w1;
        profileActivity.C5 = f;
        profileActivity.V1();
    }
}
