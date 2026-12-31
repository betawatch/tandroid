// default package

import android.content.Context;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class qv8 extends ProfileStoriesView {
    public final /* synthetic */ Context x0;
    public final /* synthetic */ ProfileActivity y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv8(ProfileActivity profileActivity, Context context, int i, long j, boolean z, ju5 ju5Var, ov8 ov8Var, wue wueVar, Context context2) {
        super(context, i, j, z, ju5Var, ov8Var, wueVar);
        this.y0 = profileActivity;
        this.x0 = context2;
    }

    @Override // org.telegram.ui.Stories.ProfileStoriesView
    public final void e(g88 g88Var) {
        qnc qncVar;
        qnc qncVar2;
        ProfileActivity profileActivity = this.y0;
        long a = profileActivity.a();
        t8b S1 = profileActivity.getMessagesController().S1();
        boolean J = S1.J(a);
        Context context = this.x0;
        if (J || S1.L(a) || S1.P(a)) {
            profileActivity.getOrCreateStoryViewer().H(context, a, g88Var);
            return;
        }
        t8d t8dVar = profileActivity.z2;
        if (t8dVar != null && (qncVar2 = t8dVar.stories) != null && !qncVar2.stories.isEmpty() && profileActivity.h1 != profileActivity.getUserConfig().n) {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.z2.stories, g88Var);
            return;
        }
        lqb lqbVar = profileActivity.y2;
        if (lqbVar == null || (qncVar = lqbVar.stories) == null || qncVar.stories.isEmpty()) {
            profileActivity.g2();
        } else {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.y2.stories, g88Var);
        }
    }
}
