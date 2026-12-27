// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc6 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ fc6 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ mc6(LaunchActivity launchActivity, fc6 fc6Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = fc6Var;
        this.d = l;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        fc6 fc6Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    fc6Var.run();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R != null) {
                            storyItem.dialogId = l.longValue();
                            gvb createOverlayStoryViewer = R.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        w51 Y = w51.Y();
                        if (Y != null) {
                            rw2.v(null, 2131744056, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    w51 Y2 = w51.Y();
                    if (Y2 != null) {
                        rw2.v(null, 2131744056, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.I1;
                try {
                    fc6Var.run();
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R2 != null) {
                            storyItem.dialogId = l.longValue();
                            gvb createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        w51 Y3 = w51.Y();
                        if (Y3 != null) {
                            rw2.v(null, 2131744056, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    w51 Y4 = w51.Y();
                    if (Y4 != null) {
                        rw2.v(null, 2131744056, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
