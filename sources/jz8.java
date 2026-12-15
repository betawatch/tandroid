// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jz8 extends l29 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz8(ProfileActivity profileActivity, Context context, long j, a aVar, zy8 zy8Var, iz8 iz8Var, h29 h29Var, c29 c29Var) {
        super(context, j, aVar, zy8Var, iz8Var, h29Var, c29Var);
        this.t1 = profileActivity;
    }

    @Override // l29
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.O1();
    }
}
