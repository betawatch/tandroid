// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class sv8 extends oy8 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv8(ProfileActivity profileActivity, Context context, long j, a aVar, iv8 iv8Var, rv8 rv8Var, ky8 ky8Var, gy8 gy8Var) {
        super(context, j, aVar, iv8Var, rv8Var, ky8Var, gy8Var);
        this.t1 = profileActivity;
    }

    @Override // oy8
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.I1();
    }
}
