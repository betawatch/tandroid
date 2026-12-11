// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ey8 extends e19 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey8(ProfileActivity profileActivity, Context context, long j, a aVar, ux8 ux8Var, dy8 dy8Var, a19 a19Var, w09 w09Var) {
        super(context, j, aVar, ux8Var, dy8Var, a19Var, w09Var);
        this.t1 = profileActivity;
    }

    @Override // e19
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.O1();
    }
}
