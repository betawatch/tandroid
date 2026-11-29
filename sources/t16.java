// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t16 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ hi5 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ t16(LaunchActivity launchActivity, hi5 hi5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = hi5Var;
        this.d = l;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        hi5 hi5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    hi5Var.run();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            lfb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        d41 Y = d41.Y();
                        if (Y != null) {
                            ht2.v(null, 2131744228, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    d41 Y2 = d41.Y();
                    if (Y2 != null) {
                        ht2.v(null, 2131744228, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.C1;
                try {
                    hi5Var.run();
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            lfb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        d41 Y3 = d41.Y();
                        if (Y3 != null) {
                            ht2.v(null, 2131744228, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    d41 Y4 = d41.Y();
                    if (Y4 != null) {
                        ht2.v(null, 2131744228, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
