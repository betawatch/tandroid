// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se6 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ pc6 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ se6(LaunchActivity launchActivity, pc6 pc6Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = pc6Var;
        this.d = l;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        pc6 pc6Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                try {
                    pc6Var.run();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R != null) {
                            storyItem.dialogId = l.longValue();
                            lwb createOverlayStoryViewer = R.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        d61 Y = d61.Y();
                        if (Y != null) {
                            ax2.v(null, 2131744053, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    d61 Y2 = d61.Y();
                    if (Y2 != null) {
                        ax2.v(null, 2131744053, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.J1;
                try {
                    pc6Var.run();
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R2 != null) {
                            storyItem.dialogId = l.longValue();
                            lwb createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        d61 Y3 = d61.Y();
                        if (Y3 != null) {
                            ax2.v(null, 2131744053, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    d61 Y4 = d61.Y();
                    if (Y4 != null) {
                        ax2.v(null, 2131744053, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
