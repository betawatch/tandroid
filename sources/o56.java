// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o56 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ g76 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ o56(LaunchActivity launchActivity, g76 g76Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = g76Var;
        this.d = l;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        g76 g76Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    g76Var.run();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            zkb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        m41 Y = m41.Y();
                        if (Y != null) {
                            lu2.u(null, 2131744193, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    m41 Y2 = m41.Y();
                    if (Y2 != null) {
                        lu2.u(null, 2131744193, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.C1;
                try {
                    g76Var.run();
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            zkb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        m41 Y3 = m41.Y();
                        if (Y3 != null) {
                            lu2.u(null, 2131744193, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    m41 Y4 = m41.Y();
                    if (Y4 != null) {
                        lu2.u(null, 2131744193, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
