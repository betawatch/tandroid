// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ny8 extends p19 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny8(ProfileActivity profileActivity, Context context, long j, a aVar, dy8 dy8Var, my8 my8Var, k19 k19Var, g19 g19Var) {
        super(context, j, aVar, dy8Var, my8Var, k19Var, g19Var);
        this.t1 = profileActivity;
    }

    @Override // p19
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.N1();
    }
}
