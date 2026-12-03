// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fw8 extends bra {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw8(ProfileActivity profileActivity, Context context, stb stbVar) {
        super(context, stbVar);
        this.Q0 = profileActivity;
    }

    @Override // bra, ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        super.D(i, f, f2, ua4Var);
        RectF rectF = ProfileActivity.a7;
        this.Q0.S3();
    }
}
