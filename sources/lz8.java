// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lz8 extends n29 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz8(ProfileActivity profileActivity, Context context, long j, a aVar, bz8 bz8Var, kz8 kz8Var, j29 j29Var, e29 e29Var) {
        super(context, j, aVar, bz8Var, kz8Var, j29Var, e29Var);
        this.t1 = profileActivity;
    }

    @Override // n29
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.O1();
    }
}
