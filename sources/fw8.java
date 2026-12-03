// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
