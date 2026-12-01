// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bv8 extends wx8 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv8(ProfileActivity profileActivity, Context context, long j, a aVar, ru8 ru8Var, av8 av8Var, sx8 sx8Var, ox8 ox8Var) {
        super(context, j, aVar, ru8Var, av8Var, sx8Var, ox8Var);
        this.t1 = profileActivity;
    }

    @Override // wx8
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.H1();
    }
}
