// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hx8 extends g09 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx8(ProfileActivity profileActivity, Context context, long j, a aVar, xw8 xw8Var, gx8 gx8Var, c09 c09Var, yz8 yz8Var) {
        super(context, j, aVar, xw8Var, gx8Var, c09Var, yz8Var);
        this.t1 = profileActivity;
    }

    @Override // g09
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.N1();
    }
}
