// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lu8 extends cpa {
    public final /* synthetic */ ProfileActivity E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu8(ProfileActivity profileActivity, Context context, trb trbVar) {
        super(context, trbVar);
        this.E0 = profileActivity;
    }

    @Override // cpa, d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        super.B(i, f, f2, e94Var);
        RectF rectF = ProfileActivity.Z6;
        this.E0.R3();
    }
}
