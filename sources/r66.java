// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r66 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ j66 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ r66(LaunchActivity launchActivity, j66 j66Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = j66Var;
        this.d = l;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        j66 j66Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    j66Var.run();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R != null) {
                            storyItem.dialogId = l.longValue();
                            qkb createOverlayStoryViewer = R.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        u41 Y = u41.Y();
                        if (Y != null) {
                            du2.v(null, 2131744056, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    u41 Y2 = u41.Y();
                    if (Y2 != null) {
                        du2.v(null, 2131744056, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.I1;
                try {
                    j66Var.run();
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R2 != null) {
                            storyItem.dialogId = l.longValue();
                            qkb createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        u41 Y3 = u41.Y();
                        if (Y3 != null) {
                            du2.v(null, 2131744056, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    u41 Y4 = u41.Y();
                    if (Y4 != null) {
                        du2.v(null, 2131744056, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
