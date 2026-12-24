// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class a19 extends y39 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a19(ProfileActivity profileActivity, Context context, long j, a aVar, q09 q09Var, z09 z09Var, u39 u39Var, p39 p39Var) {
        super(context, j, aVar, q09Var, z09Var, u39Var, p39Var);
        this.t1 = profileActivity;
    }

    @Override // y39
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.u5 = f;
        profileActivity.N1();
    }
}
