// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc6 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ mc6 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ tc6(LaunchActivity launchActivity, mc6 mc6Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = mc6Var;
        this.d = l;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        mc6 mc6Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    mc6Var.run();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R != null) {
                            storyItem.dialogId = l.longValue();
                            nvb createOverlayStoryViewer = R.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        b61 Y = b61.Y();
                        if (Y != null) {
                            yw2.v(null, 2131744056, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    b61 Y2 = b61.Y();
                    if (Y2 != null) {
                        yw2.v(null, 2131744056, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.I1;
                try {
                    mc6Var.run();
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R2 != null) {
                            storyItem.dialogId = l.longValue();
                            nvb createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        b61 Y3 = b61.Y();
                        if (Y3 != null) {
                            yw2.v(null, 2131744056, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    b61 Y4 = b61.Y();
                    if (Y4 != null) {
                        yw2.v(null, 2131744056, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
