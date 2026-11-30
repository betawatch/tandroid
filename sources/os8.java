// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class os8 extends kv8 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os8(ProfileActivity profileActivity, Context context, long j, a aVar, es8 es8Var, ns8 ns8Var, gv8 gv8Var, cv8 cv8Var) {
        super(context, j, aVar, es8Var, ns8Var, gv8Var, cv8Var);
        this.t1 = profileActivity;
    }

    @Override // kv8
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.H1();
    }
}
