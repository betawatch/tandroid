// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class q79 extends ProfileStoriesView {
    public final /* synthetic */ Context x0;
    public final /* synthetic */ ProfileActivity y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q79(ProfileActivity profileActivity, Context context, int i, long j, boolean z, af6 af6Var, n79 n79Var, krd krdVar, Context context2) {
        super(context, i, j, z, af6Var, n79Var, krdVar);
        this.y0 = profileActivity;
        this.x0 = context2;
    }

    @Override // org.telegram.ui.Stories.ProfileStoriesView
    public final void e(c89 c89Var) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        ProfileActivity profileActivity = this.y0;
        long a = profileActivity.a();
        npb S1 = profileActivity.getMessagesController().S1();
        boolean J = S1.J(a);
        Context context = this.x0;
        if (J || S1.L(a) || S1.P(a)) {
            profileActivity.getOrCreateStoryViewer().H(context, a, c89Var);
            return;
        }
        TLRPC.UserFull userFull = profileActivity.z2;
        if (userFull != null && (peerStories2 = userFull.stories) != null && !peerStories2.stories.isEmpty() && profileActivity.h1 != profileActivity.getUserConfig().n) {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.z2.stories, c89Var);
            return;
        }
        TLRPC.ChatFull chatFull = profileActivity.y2;
        if (chatFull == null || (peerStories = chatFull.stories) == null || peerStories.stories.isEmpty()) {
            profileActivity.g2();
        } else {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.y2.stories, c89Var);
        }
    }
}
