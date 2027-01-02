// default package

import android.content.Context;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ls8 extends ProfileStoriesView {
    public final /* synthetic */ Context x0;
    public final /* synthetic */ ProfileActivity y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls8(ProfileActivity profileActivity, Context context, int i, long j, boolean z, ks5 ks5Var, js8 js8Var, ave aveVar, Context context2) {
        super(context, i, j, z, ks5Var, js8Var, aveVar);
        this.y0 = profileActivity;
        this.x0 = context2;
    }

    @Override // org.telegram.ui.Stories.ProfileStoriesView
    public final void e(mq6 mq6Var) {
        nmc nmcVar;
        nmc nmcVar2;
        ProfileActivity profileActivity = this.y0;
        long a = profileActivity.a();
        o3b S1 = profileActivity.getMessagesController().S1();
        boolean J = S1.J(a);
        Context context = this.x0;
        if (J || S1.L(a) || S1.P(a)) {
            profileActivity.getOrCreateStoryViewer().H(context, a, mq6Var);
            return;
        }
        x8d x8dVar = profileActivity.z2;
        if (x8dVar != null && (nmcVar2 = x8dVar.stories) != null && !nmcVar2.stories.isEmpty() && profileActivity.h1 != profileActivity.getUserConfig().n) {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.z2.stories, mq6Var);
            return;
        }
        nlb nlbVar = profileActivity.y2;
        if (nlbVar == null || (nmcVar = nlbVar.stories) == null || nmcVar.stories.isEmpty()) {
            profileActivity.g2();
        } else {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.y2.stories, mq6Var);
        }
    }
}
