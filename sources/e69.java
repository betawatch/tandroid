// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e69 extends f99 {
    public final /* synthetic */ ProfileActivity w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e69(ProfileActivity profileActivity, Context context, long j, a aVar, u59 u59Var, d69 d69Var, a99 a99Var, w89 w89Var) {
        super(context, j, aVar, u59Var, d69Var, a99Var, w89Var);
        this.w1 = profileActivity;
    }

    @Override // f99
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.w1;
        profileActivity.w5 = f;
        profileActivity.V1();
    }
}
