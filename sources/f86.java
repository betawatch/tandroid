// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f86 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ a86 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ f86(LaunchActivity launchActivity, a86 a86Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = a86Var;
        this.d = l;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        a86 a86Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    a86Var.run();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            qmb createOverlayStoryViewer = Q.createOverlayStoryViewer();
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
                    a86Var.run();
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            qmb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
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
