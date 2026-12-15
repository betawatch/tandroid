// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tz8 extends yua {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz8(ProfileActivity profileActivity, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.Q0 = profileActivity;
    }

    @Override // yua, nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        super.w(i, f, f2, ob4Var);
        RectF rectF = ProfileActivity.s7;
        this.Q0.d4();
    }
}
