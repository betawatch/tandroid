// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s36 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ nk5 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ s36(LaunchActivity launchActivity, nk5 nk5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = nk5Var;
        this.d = l;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        nk5 nk5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    nk5Var.run();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            gib createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        b41 Y = b41.Y();
                        if (Y != null) {
                            wt2.v(null, 2131744246, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    b41 Y2 = b41.Y();
                    if (Y2 != null) {
                        wt2.v(null, 2131744246, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.C1;
                try {
                    nk5Var.run();
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            gib createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        b41 Y3 = b41.Y();
                        if (Y3 != null) {
                            wt2.v(null, 2131744246, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    b41 Y4 = b41.Y();
                    if (Y4 != null) {
                        wt2.v(null, 2131744246, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
