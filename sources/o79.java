// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o79 extends la9 {
    public final /* synthetic */ ProfileActivity w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o79(ProfileActivity profileActivity, Context context, long j, a aVar, c79 c79Var, n79 n79Var, ha9 ha9Var, da9 da9Var) {
        super(context, j, aVar, c79Var, n79Var, ha9Var, da9Var);
        this.w1 = profileActivity;
    }

    @Override // la9
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.w1;
        profileActivity.C5 = f;
        profileActivity.V1();
    }
}
