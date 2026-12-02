// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t36 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ ok5 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ t36(LaunchActivity launchActivity, ok5 ok5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = ok5Var;
        this.d = l;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        ok5 ok5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    ok5Var.run();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            hib createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        b41 Y = b41.Y();
                        if (Y != null) {
                            wt2.v(null, 2131744246, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    b41 Y2 = b41.Y();
                    if (Y2 != null) {
                        wt2.v(null, 2131744246, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.C1;
                try {
                    ok5Var.run();
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            hib createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        b41 Y3 = b41.Y();
                        if (Y3 != null) {
                            wt2.v(null, 2131744246, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    b41 Y4 = b41.Y();
                    if (Y4 != null) {
                        wt2.v(null, 2131744246, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
