// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i86 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ d86 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ i86(LaunchActivity launchActivity, d86 d86Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = d86Var;
        this.d = l;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        d86 d86Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    d86Var.run();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            smb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        m41 Y = m41.Y();
                        if (Y != null) {
                            zu2.u(null, 2131744163, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    m41 Y2 = m41.Y();
                    if (Y2 != null) {
                        zu2.u(null, 2131744163, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.D1;
                try {
                    d86Var.run();
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            smb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        m41 Y3 = m41.Y();
                        if (Y3 != null) {
                            zu2.u(null, 2131744163, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    m41 Y4 = m41.Y();
                    if (Y4 != null) {
                        zu2.u(null, 2131744163, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
