// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc6 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ hc6 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ oc6(LaunchActivity launchActivity, hc6 hc6Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = hc6Var;
        this.d = l;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        hc6 hc6Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R != null) {
                            storyItem.dialogId = l.longValue();
                            ewb createOverlayStoryViewer = R.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        x51 Y = x51.Y();
                        if (Y != null) {
                            sw2.v(null, 2131744056, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    x51 Y2 = x51.Y();
                    if (Y2 != null) {
                        sw2.v(null, 2131744056, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R2 != null) {
                            storyItem.dialogId = l.longValue();
                            ewb createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        x51 Y3 = x51.Y();
                        if (Y3 != null) {
                            sw2.v(null, 2131744056, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    x51 Y4 = x51.Y();
                    if (Y4 != null) {
                        sw2.v(null, 2131744056, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
