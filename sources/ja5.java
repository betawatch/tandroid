// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ja5 extends wu8 {
    public final /* synthetic */ byte w1 = 1;
    public final /* synthetic */ fq7 x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja5(ProfileActivity profileActivity, Context context, long j, a aVar, cs8 cs8Var, js8 js8Var, su8 su8Var, ou8 ou8Var) {
        super(context, j, aVar, cs8Var, js8Var, su8Var, ou8Var);
        this.x1 = profileActivity;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.w1) {
            case 0:
                super.invalidate();
                ((vb5) this.x1).b.invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // wu8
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
    public ja5(vb5 vb5Var, LaunchActivity launchActivity, kz0 kz0Var, mx mxVar, ia5 ia5Var) {
        super(launchActivity, kz0Var, mxVar, ia5Var);
        this.x1 = vb5Var;
    }
}
