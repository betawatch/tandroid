// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lt8 extends eoa {
    public final /* synthetic */ ProfileActivity E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt8(ProfileActivity profileActivity, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.E0 = profileActivity;
    }

    @Override // eoa, v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        super.B(i, f, f2, w94Var);
        RectF rectF = ProfileActivity.e7;
        this.E0.V3();
    }
}
