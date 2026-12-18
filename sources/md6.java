// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class md6 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ xb6 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ md6(LaunchActivity launchActivity, xb6 xb6Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = xb6Var;
        this.d = l;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        xb6 xb6Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                try {
                    xb6Var.run();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            kub createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        d51 Y = d51.Y();
                        if (Y != null) {
                            xv2.v(null, 2131744127, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    d51 Y2 = d51.Y();
                    if (Y2 != null) {
                        xv2.v(null, 2131744127, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.G1;
                try {
                    xb6Var.run();
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            kub createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        d51 Y3 = d51.Y();
                        if (Y3 != null) {
                            xv2.v(null, 2131744127, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    d51 Y4 = d51.Y();
                    if (Y4 != null) {
                        xv2.v(null, 2131744127, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
