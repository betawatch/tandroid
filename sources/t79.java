// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class t79 extends ProfileStoriesView {
    public final /* synthetic */ Context x0;
    public final /* synthetic */ ProfileActivity y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t79(ProfileActivity profileActivity, Context context, int i, long j, boolean z, if6 if6Var, q79 q79Var, h8c h8cVar, Context context2) {
        super(context, i, j, z, if6Var, q79Var, h8cVar);
        this.y0 = profileActivity;
        this.x0 = context2;
    }

    @Override // org.telegram.ui.Stories.ProfileStoriesView
    public final void e(dw8 dw8Var) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        ProfileActivity profileActivity = this.y0;
        long a = profileActivity.a();
        upb R1 = profileActivity.getMessagesController().R1();
        boolean J = R1.J(a);
        Context context = this.x0;
        if (J || R1.L(a) || R1.P(a)) {
            profileActivity.getOrCreateStoryViewer().H(context, a, dw8Var);
            return;
        }
        TLRPC.UserFull userFull = profileActivity.z2;
        if (userFull != null && (peerStories2 = userFull.stories) != null && !peerStories2.stories.isEmpty() && profileActivity.h1 != profileActivity.getUserConfig().n) {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.z2.stories, dw8Var);
            return;
        }
        TLRPC.ChatFull chatFull = profileActivity.y2;
        if (chatFull == null || (peerStories = chatFull.stories) == null || peerStories.stories.isEmpty()) {
            profileActivity.g2();
        } else {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.y2.stories, dw8Var);
        }
    }
}
