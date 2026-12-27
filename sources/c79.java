// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c79 extends o3b {
    public final /* synthetic */ ProfileActivity T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c79(ProfileActivity profileActivity, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.T0 = profileActivity;
    }

    @Override // o3b, zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        super.P(i, f, f2, ag4Var);
        RectF rectF = ProfileActivity.o7;
        this.T0.p4();
    }
}
