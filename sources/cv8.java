// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cv8 extends xx8 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv8(ProfileActivity profileActivity, Context context, long j, a aVar, su8 su8Var, bv8 bv8Var, tx8 tx8Var, px8 px8Var) {
        super(context, j, aVar, su8Var, bv8Var, tx8Var, px8Var);
        this.t1 = profileActivity;
    }

    @Override // xx8
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.I1();
    }
}
