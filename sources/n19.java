// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class n19 extends dxa {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n19(ProfileActivity profileActivity, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.Q0 = profileActivity;
    }

    @Override // dxa, nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        super.y(i, f, f2, ob4Var);
        RectF rectF = ProfileActivity.g7;
        this.Q0.f4();
    }
}
