// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r86 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ n86 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ r86(LaunchActivity launchActivity, n86 n86Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = n86Var;
        this.d = l;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        n86 n86Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                try {
                    n86Var.run();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R != null) {
                            storyItem.dialogId = l.longValue();
                            qob createOverlayStoryViewer = R.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        j41 Y = j41.Y();
                        if (Y != null) {
                            xu2.u(null, 2131744084, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    j41 Y2 = j41.Y();
                    if (Y2 != null) {
                        xu2.u(null, 2131744084, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.G1;
                try {
                    n86Var.run();
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R2 != null) {
                            storyItem.dialogId = l.longValue();
                            qob createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        j41 Y3 = j41.Y();
                        if (Y3 != null) {
                            xu2.u(null, 2131744084, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    j41 Y4 = j41.Y();
                    if (Y4 != null) {
                        xu2.u(null, 2131744084, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
