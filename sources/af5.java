// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class af5 extends j39 {
    public final /* synthetic */ byte w1 = 0;
    public final /* synthetic */ ax7 x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af5(ProfileActivity profileActivity, Context context, long j, a aVar, g09 g09Var, p09 p09Var, e39 e39Var, a39 a39Var) {
        super(context, j, aVar, g09Var, p09Var, e39Var, a39Var);
        this.x1 = profileActivity;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.w1) {
            case 0:
                super.invalidate();
                ((og5) this.x1).b.invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // j39
    public final void setCustomAvatarProgress(float f) {
        switch (this.w1) {
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.x1;
                profileActivity.C5 = f;
                profileActivity.V1();
                break;
            default:
                super.setCustomAvatarProgress(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af5(og5 og5Var, LaunchActivity launchActivity, a01 a01Var, qx qxVar, ze5 ze5Var) {
        super(launchActivity, a01Var, qxVar, ze5Var);
        this.x1 = og5Var;
    }
}
