// default package

import android.content.Context;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class az8 extends ProfileStoriesView {
    public final /* synthetic */ Context x0;
    public final /* synthetic */ ProfileActivity y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az8(ProfileActivity profileActivity, Context context, int i, long j, boolean z, sx5 sx5Var, yy8 yy8Var, wie wieVar, Context context2) {
        super(context, i, j, z, sx5Var, yy8Var, wieVar);
        this.y0 = profileActivity;
        this.x0 = context2;
    }

    @Override // org.telegram.ui.Stories.ProfileStoriesView
    public final void e(p77 p77Var) {
        nic nicVar;
        nic nicVar2;
        ProfileActivity profileActivity = this.y0;
        long a = profileActivity.a();
        deb S1 = profileActivity.getMessagesController().S1();
        boolean J = S1.J(a);
        Context context = this.x0;
        if (J || S1.L(a) || S1.P(a)) {
            profileActivity.getOrCreateStoryViewer().H(context, a, p77Var);
            return;
        }
        rzc rzcVar = profileActivity.z2;
        if (rzcVar != null && (nicVar2 = rzcVar.stories) != null && !nicVar2.stories.isEmpty() && profileActivity.h1 != profileActivity.getUserConfig().n) {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.z2.stories, p77Var);
            return;
        }
        vub vubVar = profileActivity.y2;
        if (vubVar == null || (nicVar = vubVar.stories) == null || nicVar.stories.isEmpty()) {
            profileActivity.g2();
        } else {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.y2.stories, p77Var);
        }
    }
}
