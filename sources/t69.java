// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t69 extends z2b {
    public final /* synthetic */ ProfileActivity T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t69(ProfileActivity profileActivity, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.T0 = profileActivity;
    }

    @Override // z2b, df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        super.L(i, f, f2, ef4Var);
        RectF rectF = ProfileActivity.v7;
        this.T0.k4();
    }
}
