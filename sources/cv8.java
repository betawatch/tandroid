// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
