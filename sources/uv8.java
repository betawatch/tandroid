// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class uv8 extends ProfileStoriesView {
    public final /* synthetic */ Context u0;
    public final /* synthetic */ ProfileActivity v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv8(ProfileActivity profileActivity, Context context, int i, long j, boolean z, a66 a66Var, rv8 rv8Var, stb stbVar, Context context2) {
        super(context, i, j, z, a66Var, rv8Var, stbVar);
        this.v0 = profileActivity;
        this.u0 = context2;
    }

    @Override // org.telegram.ui.Stories.ProfileStoriesView
    public final void e(yt8 yt8Var) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        ProfileActivity profileActivity = this.v0;
        long a = profileActivity.a();
        xbb O1 = profileActivity.getMessagesController().O1();
        boolean J = O1.J(a);
        Context context = this.u0;
        if (J || O1.L(a) || O1.P(a)) {
            profileActivity.getOrCreateStoryViewer().H(context, a, yt8Var);
            return;
        }
        TLRPC.UserFull userFull = profileActivity.w2;
        if (userFull != null && (peerStories2 = userFull.stories) != null && !peerStories2.stories.isEmpty() && profileActivity.e1 != profileActivity.getUserConfig().n) {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.w2.stories, yt8Var);
            return;
        }
        TLRPC.ChatFull chatFull = profileActivity.v2;
        if (chatFull == null || (peerStories = chatFull.stories) == null || peerStories.stories.isEmpty()) {
            profileActivity.T1();
        } else {
            profileActivity.getOrCreateStoryViewer().I(context, profileActivity.v2.stories, yt8Var);
        }
    }
}
