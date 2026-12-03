// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sv8 extends py8 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv8(ProfileActivity profileActivity, Context context, long j, a aVar, iv8 iv8Var, rv8 rv8Var, ly8 ly8Var, hy8 hy8Var) {
        super(context, j, aVar, iv8Var, rv8Var, ly8Var, hy8Var);
        this.t1 = profileActivity;
    }

    @Override // py8
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.I1();
    }
}
