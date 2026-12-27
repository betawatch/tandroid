// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b89 extends n4b {
    public final /* synthetic */ ProfileActivity T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b89(ProfileActivity profileActivity, Context context, krd krdVar) {
        super(context, krdVar);
        this.T0 = profileActivity;
    }

    @Override // n4b, ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        super.P(i, f, f2, bg4Var);
        RectF rectF = ProfileActivity.o7;
        this.T0.p4();
    }
}
