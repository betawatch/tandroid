// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r79 extends pa9 {
    public final /* synthetic */ ProfileActivity w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r79(ProfileActivity profileActivity, Context context, long j, a aVar, h79 h79Var, q79 q79Var, la9 la9Var, ha9 ha9Var) {
        super(context, j, aVar, h79Var, q79Var, la9Var, ha9Var);
        this.w1 = profileActivity;
    }

    @Override // pa9
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.w1;
        profileActivity.C5 = f;
        profileActivity.V1();
    }
}
