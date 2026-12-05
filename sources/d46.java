// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d46 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ oh5 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ d46(LaunchActivity launchActivity, oh5 oh5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = oh5Var;
        this.d = l;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        oh5 oh5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    oh5Var.run();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            ujb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        c41 Y = c41.Y();
                        if (Y != null) {
                            zt2.u(null, 2131744201, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    c41 Y2 = c41.Y();
                    if (Y2 != null) {
                        zt2.u(null, 2131744201, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.C1;
                try {
                    oh5Var.run();
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            ujb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        c41 Y3 = c41.Y();
                        if (Y3 != null) {
                            zt2.u(null, 2131744201, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    c41 Y4 = c41.Y();
                    if (Y4 != null) {
                        zt2.u(null, 2131744201, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
