// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g76 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ b76 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ g76(LaunchActivity launchActivity, b76 b76Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = b76Var;
        this.d = l;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        b76 b76Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    b76Var.run();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            ukb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        m41 Y = m41.Y();
                        if (Y != null) {
                            ku2.u(null, 2131744179, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    m41 Y2 = m41.Y();
                    if (Y2 != null) {
                        ku2.u(null, 2131744179, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.D1;
                try {
                    b76Var.run();
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            ukb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        m41 Y3 = m41.Y();
                        if (Y3 != null) {
                            ku2.u(null, 2131744179, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    m41 Y4 = m41.Y();
                    if (Y4 != null) {
                        ku2.u(null, 2131744179, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
