// default package

import android.content.Context;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class r09 extends ProfileStoriesView {
    public final /* synthetic */ Context x0;
    public final /* synthetic */ ProfileActivity y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r09(ProfileActivity profileActivity, Context context, int i, long j, boolean z, tx5 tx5Var, p09 p09Var, ule uleVar, Context context2) {
        super(context, i, j, z, tx5Var, p09Var, uleVar);
        this.y0 = profileActivity;
        this.x0 = context2;
    }

    @Override // org.telegram.ui.Stories.ProfileStoriesView
    public final void e(v87 v87Var) {
        flc flcVar;
        flc flcVar2;
        ProfileActivity profileActivity = this.y0;
        long a = profileActivity.a();
        xfb S1 = profileActivity.getMessagesController().S1();
        boolean J = S1.J(a);
        Context context = this.x0;
        if (J || S1.L(a) || S1.P(a)) {
            profileActivity.getOrCreateStoryViewer().H(context, a, v87Var);
            return;
        }
        l2d l2dVar = profileActivity.z2;
        if (l2dVar != null && (flcVar2 = l2dVar.stories) != null && !flcVar2.stories.isEmpty() && profileActivity.h1 != profileActivity.getUserConfig().n) {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.z2.stories, v87Var);
            return;
        }
        dxb dxbVar = profileActivity.y2;
        if (dxbVar == null || (flcVar = dxbVar.stories) == null || flcVar.stories.isEmpty()) {
            profileActivity.g2();
        } else {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.y2.stories, v87Var);
        }
    }
}
