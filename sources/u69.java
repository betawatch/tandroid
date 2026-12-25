// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u69 extends q99 {
    public final /* synthetic */ ProfileActivity w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u69(ProfileActivity profileActivity, Context context, long j, a aVar, i69 i69Var, t69 t69Var, m99 m99Var, i99 i99Var) {
        super(context, j, aVar, i69Var, t69Var, m99Var, i99Var);
        this.w1 = profileActivity;
    }

    @Override // q99
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.w1;
        profileActivity.C5 = f;
        profileActivity.V1();
    }
}
