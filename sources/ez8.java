// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ez8 extends h29 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez8(ProfileActivity profileActivity, Context context, long j, a aVar, uy8 uy8Var, dz8 dz8Var, d29 d29Var, y19 y19Var) {
        super(context, j, aVar, uy8Var, dz8Var, d29Var, y19Var);
        this.t1 = profileActivity;
    }

    @Override // h29
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.O1();
    }
}
